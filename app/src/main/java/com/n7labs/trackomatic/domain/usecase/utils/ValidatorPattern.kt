package com.n7labs.trackomatic.domain.usecase.utils

import android.util.Patterns
import java.util.regex.Pattern

object ValidatorPatterns {
    val PASSWORD_PATTERN: Pattern = Pattern.compile(
        "^" +             // start-of-string
        "(?=.*[0-9])" +         // a digit must occur at least once
        "(?=.*[a-z])" +         // a lower case letter must occur at least once
        "(?=.*[A-Z])" +         // an upper case letter must occur at least once
        "(?=.*[@#$%^&+=])" +    // a special character must occur at least once
        "(?=\\S+$)" +           // no whitespace allowed in the entire string
        ".{4,}" +               // anything, at least six places though
        "$"                     // end-of-string
    )

    val USERNAME_PATTERN: Pattern = Pattern.compile(
        "^" +             // start-of-string
        "(?=.{8,20}$)" +        // is 8-20 characters long
        "(?![_.])" +            // no _ or . at the beginning
        "(?!.*[_.]{2})" +       // no __ or _. or ._ or .. inside
        "[a-zA-Z0-9._]+" +      // allowed characters
        "(?<![_.])" +           // no _ or . at the end
        "$"                     // end-of-string
    )

    val EMAIL_PATTERN: Pattern = Patterns.EMAIL_ADDRESS

}

