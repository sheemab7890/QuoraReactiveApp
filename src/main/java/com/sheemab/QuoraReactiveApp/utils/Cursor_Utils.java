package com.sheemab.QuoraReactiveApp.utils;

// In utils package we can add helper classes and methods that can be used across the application
// Always use the timestamp of the server (NTP : Network Time Protocol) -> UTC time zone

import java.time.Instant;
import java.time.LocalDateTime;
import java.time.OffsetDateTime;
import java.time.ZoneOffset;

public class Cursor_Utils {

//    public  static boolean isValidCursor(String cursor) {
//        if(cursor == null || cursor.isEmpty()) return false;
//        try {
//            LocalDateTime.parse(cursor);
//            return true;
//        } catch (Exception e) {
//            return false;
//        }
//    }
//
//    public static LocalDateTime parseCursor(String cursor){
//        if(!isValidCursor(cursor)){
//            throw new IllegalArgumentException("Invalid cursor format");
//        }
//        return LocalDateTime.parse(cursor);
//    }

    /**
     * Validate cursor string
     */
    public static boolean isValidCursor(String cursor) {
        if (cursor == null || cursor.isEmpty()) return false;
        try {
            parseCursor(cursor);
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    /**
     * Parse cursor into LocalDateTime (normalized to UTC).
     * Works with timestamps like:
     *   - 2025-08-24T17:22:34.401+00:00
     *   - 2025-08-24T17:22:34Z
     *   - 2025-08-24T17:22:34
     */
    public static LocalDateTime parseCursor(String cursor) {
        try {
            OffsetDateTime odt = OffsetDateTime.parse(cursor);
            return odt.toInstant().atOffset(ZoneOffset.UTC).toLocalDateTime();
        } catch (Exception e) {
            // Fallback: try without timezone
            try {
                return LocalDateTime.parse(cursor);
            } catch (Exception ex) {
                throw new IllegalArgumentException("Invalid cursor format: " + cursor, ex);
            }
        }
    }

    /**
     * Convert LocalDateTime (UTC) → cursor string
     */
    public static String toCursor(LocalDateTime dateTime) {
        return dateTime.atOffset(ZoneOffset.UTC).toString();
        // e.g. 2025-08-24T17:22:34Z
    }

    /**
     * Convert Instant → cursor string
     */
    public static String toCursor(Instant instant) {
        return instant.atOffset(ZoneOffset.UTC).toString();
    }


}
