package com.tazim.studyalarm;

import android.content.Context;
import android.content.SharedPreferences;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

public class SyllabusData {

    public static class DayPlan {
        public final int day;
        public final String b1;
        public final String b2;
        public final String en;
        public final String gk;

        public DayPlan(int day, String b1, String b2, String en, String gk) {
            this.day = day;
            this.b1 = b1;
            this.b2 = b2;
            this.en = en;
            this.gk = gk;
        }
    }

    public static class TimeSlot {
        public final int hour;
        public final int minute;
        public final String timeLabel;
        public final String title;
        public final String type;
        public final boolean quiet;

        public TimeSlot(int hour, int minute, String timeLabel, String title, String type, boolean quiet) {
            this.hour = hour;
            this.minute = minute;
            this.timeLabel = timeLabel;
            this.title = title;
            this.type = type;
            this.quiet = quiet;
        }
    }

    public static final DayPlan[] DAYS = new DayPlan[]{
        new DayPlan(1, "বাঙ্গালার নব্য লেখকদিগের প্রতি নিবেদন (পৃষ্ঠা ০২)", "বাংলা সাহিত্যের ইতিহাস", "Identification of Sentence (Page 110)", "বাংলার প্রাচীন ও মধ্যযুগের ইতিহাস (পৃষ্ঠা ২১০)"),
        new DayPlan(2, "অপরিচিতা (পৃষ্ঠা ০৩)", "ভাষা, বাংলা ভাষা ও ব্যাকরণ", "Parts of Speech (Page 111)", "ইউরোপীয়দের আগমন ও ব্রিটিশ শাসনকাল (পৃষ্ঠা ২১৩)"),
        new DayPlan(3, "সাহিত্যে খেলা (পৃষ্ঠা ০৪)", "ধ্বনি ও বর্ণ, বর্ণের উচ্চারণ", "Article (Page 113)", "পাকিস্তান আমলে পূর্ব বাংলা (পৃষ্ঠা ২১৪)"),
        new DayPlan(4, "বিলাসী (পৃষ্ঠা ০৬)", "উচ্চারণের নিয়ম", "Right Form of Verbs (Page 114)", "মহান মুক্তিযুদ্ধ (পৃষ্ঠা ২১৭)"),
        new DayPlan(5, "অর্ধাঙ্গী (পৃষ্ঠা ০৭)", "ধ্বনির পরিবর্তন", "Modals & Verbals (Page 117)", "স্বাধীনতা পরবর্তী রাজনৈতিক পরিক্রমা (পৃষ্ঠা ২২১)"),
        new DayPlan(6, "যৌবনের গান (পৃষ্ঠা ০৯)", "বানান ও বানান শুদ্ধি (নিয়ম)", "Preposition & Appropriate Preposition (Page 119)", "সংবিধান ও রাজনৈতিক কাঠামো (পৃষ্ঠা ২২৩)"),
        new DayPlan(7, "জীবন ও বৃক্ষ (পৃষ্ঠা ১০)", "ণত্ব ও ষত্ব বিধান", "Connectors & Linkers (Page 121)", "বাংলাদেশ পরিচিতি (পৃষ্ঠা ২২৮)"),
        new DayPlan(8, "গন্তব্য কাবুল (পৃষ্ঠা ১২)", "সন্ধি", "Transformation (Page 123)", "জনতত্ত্ব, শিক্ষা, স্বাস্থ্য, প্রতিরক্ষা, প্রতিষ্ঠান ও পরিকল্পনা (পৃষ্ঠা ২৩০)"),
        new DayPlan(9, "মাসি-পিসি (পৃষ্ঠা ১৩)", "শব্দের শ্রেণিবিভাগ", "Completion of Sentence (Page 129)", "অর্থনীতি, শিল্প ও বাণিজ্য (পৃষ্ঠা ২৩৩)"),
        new DayPlan(10, "কপিলদাস মুর্মুর শেষ কাজ (পৃষ্ঠা ১৪)", "বাংলা ভাষার ব্যাকরণিক শব্দশ্রেণি", "Tag Question & Agreement (Page 132)", "প্রাকৃতিক সম্পদ (পৃষ্ঠা ২৩৬)"),
        new DayPlan(11, "নেকলেস (পৃষ্ঠা ১৫)", "উপসর্গ", "Phrase & Clause Identification (Page 133)", "যোগাযোগ ব্যবস্থা ও তথ্য প্রযুক্তি অবকাঠামো (পৃষ্ঠা ২৪০)"),
        new DayPlan(12, "রেইনকোট (পৃষ্ঠা ১৬)", "সমাস", "Punctuation (Page 135)", "বাংলাদেশ সম্পর্কিত অন্যান্য তথ্যাবলি (পৃষ্ঠা ২৪১)"),
        new DayPlan(13, "ঋতু বর্ণন (পৃষ্ঠা ১৮)", "ধাতু, প্রকৃতি ও প্রত্যয়", "Sentence Correction (Page 136)", "পৃথিবী পরিচিতি (পৃষ্ঠা ২৪৮)"),
        new DayPlan(14, "বিভীষণের প্রতি মেঘনাদ (পৃষ্ঠা ১৯)", "শব্দদ্বিত্ব", "Interchange of Parts of Speech (Page 156)", "মহাদেশ পরিক্রমা ও ভৌগোলিক বৈচিত্র্য (পৃষ্ঠা ২৫০)"),
        new DayPlan(15, "সোনার তরী (পৃষ্ঠা ২০)", "বচন", "Textual Information (Page 158)", "প্রথম ও দ্বিতীয় বিশ্বযুদ্ধ এবং যুদ্ধ পরবর্তী ঘটনাবলি (পৃষ্ঠা ২৫৪)"),
        new DayPlan(16, "বিদ্রোহী (পৃষ্ঠা ২১)", "সংখ্যাবাচক শব্দ", "Literature (Page 160)", "জাতিসংঘ (পৃষ্ঠা ২৫৫)"),
        new DayPlan(17, "সুচেতনা (পৃষ্ঠা ২২)", "ক্রিয়ার কাল", "Miscellaneous (Page 161)", "স্নায়ুযুদ্ধ, বিশ্ব কূটনীতি ও সামরিক কৌশল (পৃষ্ঠা ২৬০)"),
        new DayPlan(18, "প্রতিদান (পৃষ্ঠা ২৩)", "কারক ও বিভক্তি", "Written: Paragraph (Page 164)", "সামসময়িক আন্তর্জাতিক সংকট (পৃষ্ঠা ২৬২)"),
        new DayPlan(19, "তাহারেই পড়ে মনে (পৃষ্ঠা ২৪)", "বাচ্য", "Written: With & Without Clues (Page 177)", "বৈশ্বিক ও আঞ্চলিক জোট (পৃষ্ঠা ২৬৪)"),
        new DayPlan(20, "পদ্মা (পৃষ্ঠা ২৫)", "অপপ্রয়োগ ও শুদ্ধ প্রয়োগ", "Written: Explanation (Page 181)", "অর্থনৈতিক ও বাণিজ্যিক জোট এবং আর্থিক ও গবেষণা প্রতিষ্ঠান (পৃষ্ঠা ২৬৭)"),
        new DayPlan(21, "আঠারো বছর বয়স (পৃষ্ঠা ২৬)", "বাক্য প্রকরণ", "Written: Story Writing (Page 190)", "যুদ্ধ, বিপ্লব, চুক্তি, নিরাপত্তা ও মানবাধিকার সংগঠন (পৃষ্ঠা ২৬৯)"),
        new DayPlan(22, "ফেব্রুয়ারি ১৯৬৯ (পৃষ্ঠা ২৭)", "বাগর্থ", "Written: Translation (Page 193)", "তত্ত্ব, মতবাদ, বিশ্ব রাজনীতি ও ধর্ম (পৃষ্ঠা ২৭১)"),
        new DayPlan(23, "আমি কিংবদন্তির কথা বলছি (পৃষ্ঠা ২৮)", "অভিধান", "Written: Sentence Making with Words (Page 195)", "বৈশ্বিক পরিবেশ (পৃষ্ঠা ২৭৩)"),
        new DayPlan(24, "প্রত্যাবর্তনের লজ্জা (পৃষ্ঠা ২৯)", "ছন্দ ও অলঙ্কার", "Grammar রিভিশন: Day 01–08 (Page 110–128)", "আইসিটি, বিজ্ঞান ও অন্যান্য গুরুত্বপূর্ণ বিষয়াবলি (পৃষ্ঠা ২৭৬)"),
        new DayPlan(25, "লালসালু - সহপাঠ (পৃষ্ঠা ৩০)", "লিখিত অংশ: বাংলা ১ম পত্র", "Grammar রিভিশন: Day 09–16 (Page 129–160)", "বাংলাদেশ বিষয়াবলি রিভিশন: অধ্যায় ০১–০৬ (পৃষ্ঠা ২১০–২২৭)"),
        new DayPlan(26, "সিরাজউদ্দৌলা - সহপাঠ (পৃষ্ঠা ৩৩)", "লিখিত অংশ: বাংলা ২য় পত্র", "Written অংশ রিভিশন (Page 164–196)", "বাংলাদেশ বিষয়াবলি রিভিশন: অধ্যায় ০৭–১২ (পৃষ্ঠা ২২৮–২৪৭)"),
        new DayPlan(27, "গদ্য ০১–০৪ রিভিশন (পৃষ্ঠা ০২–০৬)", "ব্যাকরণ রিভিশন (Day 01–05)", "Parts of Speech, Article, Right Form of Verbs (Page 111–116)", "আন্তর্জাতিক বিষয়াবলি রিভিশন: অধ্যায় ০১–০৬ (পৃষ্ঠা ২৪৮–২৬৩)"),
        new DayPlan(28, "গদ্য ০৫–০৮ রিভিশন (পৃষ্ঠা ০৭–১২)", "ব্যাকরণ রিভিশন (Day 06–10)", "Modals, Preposition, Connectors (Page 117–122)", "আন্তর্জাতিক বিষয়াবলি রিভিশন: অধ্যায় ০৭–১২ (পৃষ্ঠা ২৬৪–২৮১)"),
        new DayPlan(29, "গদ্য ০৯–১২ রিভিশন (পৃষ্ঠা ১৩–১৭)", "ব্যাকরণ রিভিশন (Day 11–15)", "Transformation, Completion, Tag Question (Page 123–132)", "মুক্তিযুদ্ধ, সংবিধান ও অর্থনীতি বিশেষ রিভিশন (পৃষ্ঠা ২১৭, ২২৩, ২৩৩)"),
        new DayPlan(30, "কবিতা ১৩–১৬ রিভিশন (পৃষ্ঠা ১৮–২১)", "ব্যাকরণ রিভিশন (Day 16–20)", "Phrase & Clause, Correction, Interchange (Page 133, 136, 156)", "জাতিসংঘ, জোট ও সাম্প্রতিক সংকট বিশেষ রিভিশন (পৃষ্ঠা ২৫৫, ২৬২, ২৬৪)"),
        new DayPlan(31, "কবিতা ১৭–২০ রিভিশন (পৃষ্ঠা ২২–২৫)", "ব্যাকরণ রিভিশন (Day 21–24)", "Textual Information ও Literature (Page 158–160)", "সাম্প্রতিক GK: বাংলাদেশ বিষয়াবলি পূর্ণাঙ্গ রিভিশন (পৃষ্ঠা ২৮২–২৯৭)"),
        new DayPlan(32, "কবিতা ২১–২৪ রিভিশন (পৃষ্ঠা ২৬–২৯)", "সকালের মুখস্থ অংশের ওপর মডেল পরীক্ষা", "Vocabulary, Idiom, Spelling ও Group Verb পরীক্ষা (Page 140–155)", "সাম্প্রতিক GK: আন্তর্জাতিক বিষয়াবলি পূর্ণাঙ্গ রিভিশন (পৃষ্ঠা ২৯৮+)"),
        new DayPlan(33, "সহপাঠ: লালসালু ও সিরাজউদ্দৌলা (পৃষ্ঠা ৩০–৩৫)", "সন্ধি, সমাস, প্রত্যয় ও কারক বিশেষ অনুশীলন", "Translation, Paragraph ও Explanation (Page 164, 181, 193)", "বিগত বছরের প্রশ্ন সমাধান: বাংলাদেশ বিষয়াবলি (পৃষ্ঠা ২১০–২৪৭)"),
        new DayPlan(34, "১ম পত্রের গুরুত্বপূর্ণ উক্তি ও লেখক পরিচিতি (পৃষ্ঠা ০২–৩৫)", "বানান, অপপ্রয়োগ ও বাক্য প্রকরণ", "Sentence Making, Clues ও Story Writing (Page 177, 190, 195)", "বিগত বছরের প্রশ্ন সমাধান: আন্তর্জাতিক বিষয়াবলি (পৃষ্ঠা ২৪৮–২৮১)"),
        new DayPlan(35, "বাংলা ১ম পত্র পূর্ণাঙ্গ মডেল টেস্ট", "বাংলা ২য় পত্র পূর্ণাঙ্গ মডেল টেস্ট", "English (MCQ + Written) পূর্ণাঙ্গ মডেল টেস্ট", "সাধারণ জ্ঞান পূর্ণাঙ্গ মডেল টেস্ট"),
        new DayPlan(36, "পূর্ণাঙ্গ মডেল টেস্ট ০১ (বাংলা ১ম)", "পূর্ণাঙ্গ মডেল টেস্ট ০১ (বাংলা ২য়)", "পূর্ণাঙ্গ মডেল টেস্ট ০১ (English)", "পূর্ণাঙ্গ মডেল টেস্ট ০১ (GK) ও ভুল প্রশ্ন নোট"),
        new DayPlan(37, "পূর্ণাঙ্গ মডেল টেস্ট ০২ (বাংলা ১ম)", "পূর্ণাঙ্গ মডেল টেস্ট ০২ (বাংলা ২য় ও দুর্বল টপিক)", "পূর্ণাঙ্গ মডেল টেস্ট ০২ (English Grammar ঝালাই)", "পূর্ণাঙ্গ মডেল টেস্ট ০২ (GK)"),
        new DayPlan(38, "পূর্ণাঙ্গ মডেল টেস্ট ০৩ (বাংলা ১ম)", "পূর্ণাঙ্গ মডেল টেস্ট ০৩ ও সব মুখস্থ অংশ রিভিশন", "পূর্ণাঙ্গ মডেল টেস্ট ০৩ ও সব Vocab রিভিশন", "পূর্ণাঙ্গ মডেল টেস্ট ০৩ (GK)"),
        new DayPlan(39, "পূর্ণাঙ্গ মডেল টেস্ট ০৪ (বাংলা ১ম)", "পূর্ণাঙ্গ মডেল টেস্ট ০৪ (লিখিত অনুশীলন)", "পূর্ণাঙ্গ মডেল টেস্ট ০৪ (Written অনুশীলন)", "পূর্ণাঙ্গ মডেল টেস্ট ০৪ ও সাম্প্রতিক GK রিভিশন"),
        new DayPlan(40, "শর্ট নোট ও ভুল প্রশ্ন রিভিশন (নতুন পড়া নয়)", "শর্ট নোট ও মুখস্থ অংশ একনজর দেখা", "শর্ট নোট ও গুরুত্বপূর্ণ Rules একনজর দেখা", "সাম্প্রতিক GK ও শর্ট নোট চূড়ান্ত রিভিশন")
    };

    public static final TimeSlot[] SLOTS = new TimeSlot[]{
        new TimeSlot(5, 30, "05:30 AM", "ঘুম থেকে ওঠা, ফজরের নামাজ ও ফ্রেশ হওয়া", "quiet", true),
        new TimeSlot(6, 0, "06:00 AM", "সকালের মুখস্থ অংশ (১ ঘণ্টা)", "vocab", false),
        new TimeSlot(7, 30, "07:30 AM", "বাংলা ১ম পত্র (১.২৫ ঘণ্টা)", "b1", false),
        new TimeSlot(8, 45, "08:45 AM", "বাংলা ২য় পত্র (১.২৫ ঘণ্টা)", "b2", false),
        new TimeSlot(10, 0, "10:00 AM", "English (১.২৫ ঘণ্টা)", "en", false),
        new TimeSlot(11, 15, "11:15 AM", "সাধারণ জ্ঞান (১.২৫ ঘণ্টা)", "gk", false),
        new TimeSlot(12, 30, "12:30 PM", "গোসল, জোহরের নামাজ ও দুপুরের খাবার", "break", false),
        new TimeSlot(13, 30, "01:30 PM", "দুপুরের রিভিশন ও শর্ট নোট গোছানো (১ ঘণ্টা)", "rev", false),
        new TimeSlot(14, 30, "02:30 PM", "দুপুরের ঘুম ও বিশ্রাম (১.৫ ঘণ্টা)", "quiet", true),
        new TimeSlot(16, 30, "04:30 PM", "লাইভ ক্লাস - সেশন ০১ (২ ঘণ্টা)", "class1", false),
        new TimeSlot(19, 0, "07:00 PM", "লাইভ ক্লাস - সেশন ০২ (২ ঘণ্টা)", "class2", false),
        new TimeSlot(21, 30, "09:30 PM", "প্রশ্নব্যাংক সমাধান ও দিনশেষ মূল্যায়ন (২.৫ ঘণ্টা)", "qb", false),
        new TimeSlot(0, 0, "12:00 AM", "রাতের নিবিড় ঘুম (মোট ৭ ঘণ্টা ঘুম)", "quiet", true)
    };

    public static String getTodayStr() {
        return new SimpleDateFormat("yyyy-MM-dd", Locale.US).format(new Date());
    }

    public static DayPlan syncAndGetTodayPlan(Context ctx) {
        SharedPreferences prefs = ctx.getSharedPreferences("StudyAlarmPrefs", Context.MODE_PRIVATE);
        String today = getTodayStr();
        String startDate = prefs.getString("start_date", "");
        if (startDate.isEmpty()) {
            startDate = today;
            prefs.edit().putString("start_date", startDate).apply();
        }

        int currentDay = prefs.getInt("current_day", 1);
        String lastCalDate = prefs.getString("last_cal_date", "");

        if (lastCalDate.isEmpty()) {
            prefs.edit().putString("last_cal_date", today).apply();
        } else if (!lastCalDate.equals(today) && today.compareTo(startDate) >= 0) {
            boolean lastDone = prefs.getBoolean("done_" + lastCalDate, false);
            if (lastDone) {
                currentDay = Math.min(40, currentDay + 1);
            }
            prefs.edit()
                .putInt("current_day", currentDay)
                .putString("last_cal_date", today)
                .apply();
        }

        int idx = Math.max(0, Math.min(39, currentDay - 1));
        return DAYS[idx];
    }

    public static String getTopicDetail(TimeSlot slot, DayPlan plan) {
        switch (slot.type) {
            case "vocab":
                return "এক কথায় প্রকাশ, সমার্থক শব্দ, Vocab, Idiom ও সাম্প্রতিক GK (পৃষ্ঠা ২৮২, ২৯৮)";
            case "b1":
                return plan.b1;
            case "b2":
                return plan.b2;
            case "en":
                return plan.en;
            case "gk":
                return plan.gk;
            case "rev":
                return "সকালের পড়া ৪টি টপিকের মূল পয়েন্ট ও শর্ট নোট রিভিশন";
            case "class1":
            case "class2":
                return "অনলাইন লাইভ ক্লাস ও গুরুত্বপূর্ণ প্রশ্ন নোট করা";
            case "qb":
                return "আজকের পড়া টপিকগুলোর প্রশ্নব্যাংক সমাধান ও অ্যাপে দিনশেষ মূল্যায়ন (হ্যাঁ/না)";
            case "quiet":
                return "মেস কুইয়েট মোড: কোনো ভয়েস বাজবে না (শুধু মৃদু ভাইব্রেশন)";
            default:
                return "নামাজ, খাবার ও বিশ্রাম";
        }
    }
}

