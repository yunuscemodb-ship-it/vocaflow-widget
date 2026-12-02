package com.vocaflow.widget;
import android.appwidget.*; import android.content.*;
public class RefreshReceiver extends BroadcastReceiver { public void onReceive(Context c,Intent i){AppWidgetManager m=AppWidgetManager.getInstance(c); int[] ids=m.getAppWidgetIds(new ComponentName(c,WordWidgetProvider.class)); WordWidgetProvider.refresh(c,m,ids);} }
