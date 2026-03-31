package org.example.shoppingcart;

import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.ResourceBundle;

public class LocalizationService {

    /**
     * Loads all key-value pairs from the appropriate MessagesBundle file.
     */
    public static Map<String, String> getLocalizedStrings(Locale locale) {
        Map<String, String> strings = new HashMap<>();

        try {
            ResourceBundle bundle = ResourceBundle.getBundle(
                    "org.example.shoppingcart.i18n.MessagesBundle",
                    locale
            );

            for (String key : bundle.keySet()) {
                strings.put(key, bundle.getString(key));
            }

        } catch (Exception e) {
            System.err.println("Failed to load resource bundle for locale: " + locale);

            // Fallback to English
            try {
                ResourceBundle fallback = ResourceBundle.getBundle(
                        "org.example.shoppingcart.i18n.MessagesBundle",
                        new Locale("en", "US")
                );
                for (String key : fallback.keySet()) {
                    strings.put(key, fallback.getString(key));
                }
            } catch (Exception ex) {
                // Last-resort hardcoded defaults
                strings.put("title", "Shopping Cart App");
                strings.put("select_language", "Select the language:");
                strings.put("confirm_language", "Confirm Language");
                strings.put("enter_num_items", "Enter number of items:");
                strings.put("enter_items", "Enter Items");
                strings.put("calculate_total", "Calculate Total");
                strings.put("total", "Total =");
            }
        }

        return strings;
    }
}