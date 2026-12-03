package com.tazim.studyalarm;

import android.app.AlarmManager;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.media.AudioAttributes;
import android.os.Build;
import android.os.Bundle;
import android.os.PowerManager;
import android.os.VibrationEffect;
import android.os.Vibrator;
import android.speech.tts.TextToSpeech;
import android.speech.tts.UtteranceProgressListener;
import android.speech.tts.Voice;
import java.util.Locale;

public class AlarmReceiver extends BroadcastReceiver {

    private TextToSpeech tts;

    @Override
    public void onReceive(Context context, Intent intent) {
        int slotIndex = intent.getIntExtra("slot_index", 0);
        if (slotIndex < 0 || slotIndex >= SyllabusData.SLOTS.length) slotIndex = 0;

        AlarmManager am = (AlarmManager) context.getSystemService(Context.ALARM_SERVICE);
        if (am != null) {
            AlarmScheduler.scheduleSlot(context, am, slotIndex);
        }

        SyllabusData.DayPlan plan = SyllabusData.syncAndGetTodayPlan(context);
        SyllabusData.TimeSlot slot = SyllabusData.SLOTS[slotIndex];
        String detail = SyllabusData.getTopicDetail(slot, plan);

        vibratePhone(context, slot.quiet);
        showNotification(context, "Day " + plan.day + " • " + slot.title, detail, slot.quiet);

        if (slot.quiet) {
            return;
        }

        PowerManager pm = (PowerManager) context.getSystemService(Context.POWER_SERVICE);
        final PowerManager.WakeLock wakeLock = pm != null
                ? pm.newWakeLock(PowerManager.PARTIAL_WAKE_LOCK, "StudyAlarm:VoiceWakeLock")
                : null;
        if (wakeLock != null) {
            wakeLock.acquire(25000L);
        }

        final PendingResult pendingResult = goAsync();
        final String bnSpeech = "Day " + plan.day + ". এখন " + slot.title + "। আজকের টপিক: " + detail + "।";
        final String enSpeech = "Day " + plan.day + ". It is time for " + slot.title + ". Today's topic is " + detail + ".";

        tts = new TextToSpeech(context.getApplicationContext(), status -> {
            if (status == TextToSpeech.SUCCESS && tts != null) {
                speakWithSweetFemaleVoice(tts, bnSpeech, enSpeech, () -> {
                    cleanup(wakeLock, pendingResult);
                });
            } else {
                cleanup(wakeLock, pendingResult);
            }
        });
    }

    private void cleanup(PowerManager.WakeLock wakeLock, PendingResult pendingResult) {
        try {
            if (tts != null) {
                tts.stop();
                tts.shutdown();
                tts = null;
            }
        } catch (Exception ignored) {}
        try {
            if (wakeLock != null && wakeLock.isHeld()) {
                wakeLock.release();
            }
        } catch (Exception ignored) {}
        try {
            pendingResult.finish();
        } catch (Exception ignored) {}
    }

    public static void speakWithSweetFemaleVoice(TextToSpeech engine, String bnText, String enText, Runnable onFinish) {
        boolean hasBangla = false;
        Locale bnLocale = new Locale("bn", "BD");
        int res = engine.isLanguageAvailable(bnLocale);
        if (res >= TextToSpeech.LANG_AVAILABLE) {
            engine.setLanguage(bnLocale);
            hasBangla = true;
        } else {
            engine.setLanguage(Locale.US);
        }

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.LOLLIPOP) {
            try {
                Voice bestFemale = null;
                String targetPrefix = hasBangla ? "bn" : "en";
                for (Voice v : engine.getVoices()) {
                    String lang = v.getLocale().getLanguage().toLowerCase(Locale.US);
                    String name = v.getName().toLowerCase(Locale.US);
                    if (lang.startsWith(targetPrefix)) {
                        if (name.contains("female") || name.contains("woman") || name.contains("-f-") || name.contains("samantha") || name.contains("heera") || name.contains("kalpana")) {
                            bestFemale = v;
                            break;
                        }
                        if (bestFemale == null) {
                            bestFemale = v;
                        }
                    }
                }
                if (bestFemale != null) {
                    engine.setVoice(bestFemale);
                }
            } catch (Exception ignored) {}

            AudioAttributes attrs = new AudioAttributes.Builder()
                    .setUsage(AudioAttributes.USAGE_ALARM)
                    .setContentType(AudioAttributes.CONTENT_TYPE_SPEECH)
                    .build();
            engine.setAudioAttributes(attrs);
        }

        engine.setPitch(1.16f);
        engine.setSpeechRate(0.94f);

        engine.setOnUtteranceProgressListener(new UtteranceProgressListener() {
            @Override
            public void onStart(String utteranceId) {}

            @Override
            public void onDone(String utteranceId) {
                if (onFinish != null) onFinish.run();
            }

            @Override
            public void onError(String utteranceId) {
                if (onFinish != null) onFinish.run();
            }
        });

        Bundle params = new Bundle();
        params.putInt(TextToSpeech.Engine.KEY_PARAM_STREAM, android.media.AudioManager.STREAM_ALARM);
        String textToSpeak = hasBangla ? bnText : enText;
        engine.speak(textToSpeak, TextToSpeech.QUEUE_FLUSH, params, "study_utterance");
    }

    public static void vibratePhone(Context ctx, boolean isQuiet) {
        Vibrator vib = (Vibrator) ctx.getSystemService(Context.VIBRATOR_SERVICE);
        if (vib == null) return;
        long[] pattern = isQuiet ? new long[]{0, 300, 180, 300, 180, 300} : new long[]{0, 400, 150, 400};
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            vib.vibrate(VibrationEffect.createWaveform(pattern, -1));
        } else {
            vib.vibrate(pattern, -1);
        }
    }

    private void showNotification(Context ctx, String title, String body, boolean isQuiet) {
        NotificationManager nm = (NotificationManager) ctx.getSystemService(Context.NOTIFICATION_SERVICE);
        if (nm == null) return;

        String channelId = isQuiet ? "study_quiet_channel" : "study_voice_channel";
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            NotificationChannel ch = new NotificationChannel(
                    channelId,
                    isQuiet ? "Mess Quiet Alarms" : "Study Voice Alarms",
                    isQuiet ? NotificationManager.IMPORTANCE_LOW : NotificationManager.IMPORTANCE_HIGH
            );
            ch.setSound(null, null);
            nm.createNotificationChannel(ch);
        }

        Intent openIntent = new Intent(ctx, MainActivity.class);
        int flags = PendingIntent.FLAG_UPDATE_CURRENT;
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M) flags |= PendingIntent.FLAG_IMMUTABLE;
        PendingIntent pi = PendingIntent.getActivity(ctx, 0, openIntent, flags);

        android.app.Notification.Builder builder = Build.VERSION.SDK_INT >= Build.VERSION_CODES.O
                ? new android.app.Notification.Builder(ctx, channelId)
                : new android.app.Notification.Builder(ctx);

        builder.setSmallIcon(android.R.drawable.ic_lock_idle_alarm)
                .setContentTitle(title)
                .setContentText(body)
                .setStyle(new android.app.Notification.BigTextStyle().bigText(body))
                .setContentIntent(pi)
                .setAutoCancel(true);

        nm.notify(2026, builder.build());
    }
}

