package LogFileAnalyzer;

import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class Main {
    static class LogEntry {
        String timestamp;
        String level;
        String service;
        String message;
        int durationMs;

        LogEntry(String timestamp, String level, String service, String message, int durationMs) {
            this.timestamp = timestamp;
            this.level = level;
            this.service = service;
            this.message = message;
            this.durationMs = durationMs;
        }

        @Override
        public String toString() {
            return String.format("LogEntry{timestamp='%s', level='%s', service='%s', message='%s', durationMs=%d}", timestamp, level, service, message, durationMs);
        }
    }

    static class LogAnalyzer {
        private final List<LogEntry> logs;

        LogAnalyzer(List<LogEntry> logs) {
            this.logs = logs;
        }

        Map<String, Long> countsByLevel() {
            return logs.stream()
                    .collect(Collectors.groupingBy(log -> log.level, LinkedHashMap::new, Collectors.counting()));
        }

        Map<String, Long> errorsByService() {
            return logs.stream()
                    .filter(log -> log.level.equals("ERROR"))
                    .collect(Collectors.groupingBy(log -> log.service, LinkedHashMap::new, Collectors.counting()));
        }

        List<LogEntry> slowRequests(int threshold) {
            return logs.stream()
                    .filter(log -> log.durationMs >= threshold)
                    .sorted((a, b) -> Integer.compare(b.durationMs, a.durationMs))
                    .collect(Collectors.toList());
        }
    }

    public static void main(String[] args) {
        List<LogEntry> logs = Arrays.asList(
                new LogEntry("2026-07-05T08:10:00", "INFO", "Auth", "Application started", 10),
                new LogEntry("2026-07-05T08:11:00", "ERROR", "DB", "Database connection failed", 250),
                new LogEntry("2026-07-05T08:12:00", "WARN", "API", "Cache miss", 30),
                new LogEntry("2026-07-05T08:13:00", "ERROR", "API", "Null pointer exception", 120),
                new LogEntry("2026-07-05T08:14:00", "INFO", "API", "Request completed", 90)
        );

        LogAnalyzer analyzer = new LogAnalyzer(logs);

        System.out.println("Logs:");
        logs.forEach(System.out::println);
        System.out.println("\nCounts by level: " + analyzer.countsByLevel());
        System.out.println("\nErrors by service: " + analyzer.errorsByService());
        System.out.println("\nSlow requests (>=100ms):");
        analyzer.slowRequests(100).forEach(System.out::println);
    }
}
