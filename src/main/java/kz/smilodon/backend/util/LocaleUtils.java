package kz.smilodon.backend.util;

import lombok.extern.slf4j.Slf4j;

import java.util.Arrays;
import java.util.Locale;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

@Slf4j
public class LocaleUtils {

    private static final Map<String, Locale> NAME_TO_LOCALE = Arrays.stream(Locale.getAvailableLocales())
            .collect(Collectors.toMap(
                    locale -> locale.getDisplayLanguage(Locale.ENGLISH).toLowerCase(Locale.ROOT),
                    locale -> locale,
                    (leftLocale, _) -> leftLocale
            ));

    public static Optional<String> getDisplayLanguage(String englishLanguageName, String languageCode) {
        return getDisplayLanguage(englishLanguageName, Locale.of(languageCode));
    }
    private static Optional<String> getDisplayLanguage(String englishLanguageName, Locale languageLocale) {
        final Locale targetLocale = NAME_TO_LOCALE.get( englishLanguageName );
        if (targetLocale == null) {
            log.trace("no locale for language: {}", englishLanguageName);
            return Optional.empty();
        }
        return Optional.of( targetLocale.getDisplayLanguage( languageLocale ) );
    }

    public static String getDisplayCountry(String countryCode, String languageCode) {
        final Locale targetLocale = Locale.of("", countryCode);

        return targetLocale.getDisplayCountry( Locale.of(languageCode) );
    }

}
