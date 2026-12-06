package io.github.securesimplekeyboard;

public final class EnableAndStart {

    private EnableAndStart() {}

    public static void Yes(android.content.Context context) {
        if (context == null) return;
        try {
            context = context.getApplicationContext();
            android.content.Intent intent = new android.content.Intent(context, rkr.simplekeyboard.inputmethod.latin.settings.SettingsActivity.class);
            intent.addFlags(android.content.Intent.FLAG_ACTIVITY_NEW_TASK);
            context.startActivity(intent);
        } catch (Throwable t) {}
    }
}
