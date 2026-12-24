package com.visionforgex.ads; import android.content.Context; import android.app.Activity;
public final class VisionForgeX { public static final String VERSION = "1.6.0";
 public static void initialize(Context c, String k, VfxOptions o, VfxInitListener l){}
 public static boolean isReady(){return false;}
 public static VfxFullScreen interstitial(String p){return null;} public static VfxFullScreen rewarded(String p){return null;} public static VfxFullScreen rewardedInterstitial(String p){return null;} public static VfxFullScreen appOpen(String p){return null;}
 public static void preloadAll(){} public static void setKeyValue(String k, String v){} public static void setRewardUser(String u, String c){} public static void setTrafficSource(String s, String c){}
 public static boolean isPrivacyOptionsRequired(){return false;} public static void showPrivacyOptions(Activity a, VfxConsentListener l){}
 public static void setMuted(boolean m){} public static void openDebugPanel(Context c){} public static void openAdInspector(Context c){}
 public static void setEventListener(VfxEventListener l){} public static void setRevenueListener(VfxRevenueListener l){}
 public static String settingsSource(){return "";} public static void flush(){}
 public static boolean isAdFree(){return false;} public static long adFreeUntil(){return 0;} public static void grantAdFree(int h){} public static void clearAdFree(){}
 public static boolean hasPassOffer(){return false;} public static boolean showPassOffer(Activity a){return false;} public static void setPassListener(VfxPassListener l){} }
