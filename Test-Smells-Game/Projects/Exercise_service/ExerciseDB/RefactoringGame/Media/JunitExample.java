package com.dariotintore.tesi;

public class MediaWiki {

    public static String decode(String s) {
        if (s == null) {
            return null;
        }

        if (s.equals("&#039;")) {
            return "’"; 
        }
        if (s.equals("&quot;")) {
            return "\"";
        }

        return s
            .replace("&lt;", "<")
            .replace("&gt;", ">")
            .replace("&amp;", "&")
            .replace("&apos;", "'"); 
    }

    public static boolean isEntity(String s) {
        if (s == null) return false;
        return s.startsWith("&") && s.endsWith(";");
    }

    public static int countEntities(String s) {
        if (s == null || s.isEmpty()) return 0;
        int count = 0;
        for (int i = 0; i < s.length(); i++) {
            if (s.charAt(i) == '&') {
                int semi = s.indexOf(';', i + 1);
                if (semi > i + 1) { 
                    count++;
                    i = semi;
                }
            }
        }
        return count;
    }

    public static String stripTags(String s) {
        if (s == null) return null;
        return s.replaceAll("<[^>]*>", "");
    }

    public static String toWikiLink(String title) {
        if (title == null) return null;
        String t = title.trim();
        return "[[" + t + "]]";
    }

    public static String encodeBasic(String s) {
        if (s == null) return null;
        return s
            .replace("&", "&amp;")
            .replace("<", "&lt;")
            .replace(">", "&gt;")
            .replace("\"", "&quot;")
            .replace("'", "&apos;");
    }

    public static String normalizeWhitespace(String s) {
        if (s == null) return null;
        return s.trim().replaceAll("\\s+", " ");
    }
}
