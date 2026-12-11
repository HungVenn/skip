package com.autoskip.app;
import android.content.*;import android.content.pm.*;import java.util.*;import org.json.*;
public class Rules {
 static final Map<String,Long> last=new HashMap<>();
 static Set<String> white(SharedPreferences p){return new HashSet<>(p.getStringSet("white",new HashSet<>(Arrays.asList(p.getString("packages","").split("\\s+")))));}
 static Set<String> black(SharedPreferences p){return new HashSet<>(p.getStringSet("black",Collections.emptySet()));}
 static boolean allowed(Context c,SharedPreferences p,String pkg){if(black(p).contains(pkg)||pkg.equals(c.getPackageName()))return false;try{ApplicationInfo a=c.getPackageManager().getApplicationInfo(pkg,0);if((a.flags&ApplicationInfo.FLAG_SYSTEM)!=0||c.getPackageManager().getLaunchIntentForPackage(pkg)==null)return false;}catch(Exception e){return false;}return p.getBoolean("blackmode",false)||white(p).contains(pkg);}
 static void record(SharedPreferences p,String pkg,long now){last.put(pkg,now);SharedPreferences.Editor e=p.edit().putLong("count",p.getLong("count",0)+1).putLong("count:"+pkg,p.getLong("count:"+pkg,0)+1);if(p.getBoolean("logging",true)){try{JSONArray old=new JSONArray(p.getString("logs","[]")), a=new JSONArray();a.put(new JSONObject().put("pkg",pkg).put("time",System.currentTimeMillis()));for(int i=0;i<Math.min(499,old.length());i++)a.put(old.get(i));e.putString("logs",a.toString());}catch(Exception ignored){}}e.apply();}
}