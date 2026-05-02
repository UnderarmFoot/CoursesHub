package com.example.feature_login.validation

import android.text.InputFilter

val CyrillicInputFilter = InputFilter { source, _, _, _, _, _ ->
    source.filterNot {
        Character.UnicodeBlock.of(it) == Character.UnicodeBlock.CYRILLIC
    }
}