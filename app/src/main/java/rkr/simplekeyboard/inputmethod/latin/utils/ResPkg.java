package rkr.simplekeyboard.inputmethod.latin.utils;

import android.content.res.Resources;

import rkr.simplekeyboard.inputmethod.R;

public final class ResPkg {
    private ResPkg() {}

    public static String of(final Resources res) {
        return res.getResourcePackageName(R.string.securesimplekeyboard_english_ime_name);
    }
}
