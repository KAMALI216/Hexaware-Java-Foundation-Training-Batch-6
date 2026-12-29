
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;
import java.util.*;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class ServerLogAnalytics {

    // LogEntry Record
    record LogEntry(
            LocalDateTime timestamp,
            String level,
            String service,
            double responseTime,
            String message
    ) {}

    // Parse a log line
    static Optional<LogEntry> parseLog(String line) {

        try {
            String[] parts = line.split("\\|", 5);

            if (parts.length != 5) {
                throw new IllegalArgumentException("Invalid log format");
            }

            LocalDateTime timestamp =
                    LocalDateTime.parse(parts[0]);

            String level = parts[1].trim();
            String service = parts[2].trim();
            double responseTime = Double.parseDouble(parts[3].trim());
            String message = parts[4].trim();

            if (level.isEmpty() || service.isEmpty() || message.isEmpty()
                    || responseTime < 0) {
                throw new IllegalArgumentException("Invalid log values");
            }

            return Optional.of(
                    new LogEntry(timestamp, level, service,
                            responseTime, message)
            );

        } catch (Exception e) {
            System.out.println("Malformed line skipped: " + line);
            return Optional.empty();
        }
    }

    public static void main(String[] args) throws IOException {

        // Sample log file
        Path file = Path.of("server.log");

        // Create sample file if it does not exist
        if (Files.notExists(file)) {

            List<String> sampleLogs = List.of(
                    "2026-12-29T10:05:12|ERROR|Auth|250|Database connection failed",
                    "2026-12-29T10:15:30|INFO|Payment|120|Payment successful",
                    "2026-12-29T10:25:45|ERROR|Auth|350|Invalid login credentials",
                    "2026-12-29T11:05:10|ERROR|Payment|450|Payment gateway timeout",
                    "2026-12-29T11:15:20|WARN|User|180|Slow response detected",
                    "2026-12-29T11:25:30|ERROR|User|300|Database connection failed",
                    "2026-12-29T12:05:40|ERROR|Auth|500|Session expired",
                    "2026-12-29T12:15:50|INFO|Payment|100|Payment successful",
                    "2026-12-29T12:25:55|ERROR|Payment|600|Service unavailable",
                    "2026-12-29T13:05:10|ERROR|User|200|Invalid request",
                    "2026-12-29T13:15:20|ERROR|Auth|700|Authentication failed",
                    "INVALID LOG LINE"
            );

            Files.write(file, sampleLogs);
        }

        // TASK 1: Read file and parse log entries

        System.out.println("\nTASK 1: READ LOG FILE");

        List<LogEntry> logs;

        try (Stream<String> lines = Files.lines(file)) {

            logs = lines
                    .map(ServerLogAnalytics::parseLog)
                    .flatMap(Optional::stream)
                    .collect(Collectors.toList());
        }

        System.out.println("Total valid log entries: " + logs.size());

        logs.forEach(System.out::println);


        // TASK 2: First 10 distinct error messages

        System.out.println("\nTASK 2: DISTINCT ERROR MESSAGES");

        List<String> errorMessages = logs.stream()
                .filter(log -> log.level().equalsIgnoreCase("ERROR"))
                .map(LogEntry::message)
                .flatMap(message -> Arrays.stream(message.split(";")))
                .map(String::trim)
                .filter(message -> !message.isEmpty())
                .sorted()
                .distinct()
                .limit(10)
                .collect(Collectors.toList());

        errorMessages.forEach(System.out::println);


        // TASK 3A: Errors per hour using groupingBy and counting

        System.out.println("\nTASK 3A: ERRORS PER HOUR");

        Map<LocalDateTime, Long> errorsPerHour = logs.stream()
                .filter(log -> log.level().equalsIgnoreCase("ERROR"))
                .collect(Collectors.groupingBy(
                        log -> log.timestamp().truncatedTo(ChronoUnit.HOURS),
                        TreeMap::new,
                        Collectors.counting()
                ));

        errorsPerHour.forEach((hour, count) ->
                System.out.println(hour + " = " + count + " errors")
        );


        // TASK 3B: Average response time per service

        System.out.println("\n AVERAGE RESPONSE TIME");

        Map<String, Double> averageResponse = logs.stream()
                .collect(Collectors.groupingBy(
                        LogEntry::service,
                        TreeMap::new,
                        Collectors.averagingDouble(LogEntry::responseTime)
                ));

        averageResponse.forEach((service, average) ->
                System.out.printf("%s = %.2f ms%n", service, average)
        );


        // TASK 4A: Maximum response time using reduce

        System.out.println("\n MAX USING REDUCE ");

        Optional<LogEntry> maxUsingReduce = logs.stream()
                .reduce((a, b) ->
                        a.responseTime() > b.responseTime() ? a : b
                );

        maxUsingReduce.ifPresent(log ->
                System.out.println("Maximum response: " + log)
        );


        // TASK 4B: Maximum response time using max()

        System.out.println("\n MAX USING MAX() ");

        Optional<LogEntry> maxUsingMax = logs.stream()
                .max(Comparator.comparingDouble(LogEntry::responseTime));

        maxUsingMax.ifPresent(log ->
                System.out.println("Maximum response: " + log)
        );


        // TASK 4C: Service list using joining()

        System.out.println("\n TASK 4C: SERVICE LIST ");

        String serviceList = logs.stream()
                .map(LogEntry::service)
                .distinct()
                .sorted()
                .collect(Collectors.joining(", "));

        System.out.println("Services: " + serviceList);


        // TASK 5: Compare Stream, Loop and Parallel Stream

        System.out.println("\nTASK 5: PERFORMANCE COMPARISON ");

        // Generate 100,000 sample log entries
        List<String> largeLogs = new ArrayList<>();

        for (int i = 0; i < 100000; i++) {

            String level = (i % 5 == 0) ? "ERROR" : "INFO";

            largeLogs.add(
                    "2026-12-29T10:15:30|" +
                            level + "|" +
                            "Service" + (i % 5) + "|" +
                            (100 + (i % 500)) + "|" +
                            "Message" + (i % 20)
            );
        }


        // Stream version

        long streamStart = System.nanoTime();

        long streamCount = largeLogs.stream()
                .map(ServerLogAnalytics::parseLog)
                .flatMap(Optional::stream)
                .filter(log -> log.level().equalsIgnoreCase("ERROR"))
                .count();

        long streamEnd = System.nanoTime();


        // Loop version

        long loopStart = System.nanoTime();

        long loopCount = 0;

        for (String line : largeLogs) {

            Optional<LogEntry> result = parseLog(line);

            if (result.isPresent()
                    && result.get().level().equalsIgnoreCase("ERROR")) {
                loopCount++;
            }
        }

        long loopEnd = System.nanoTime();


        // Parallel Stream version

        long parallelStart = System.nanoTime();

        long parallelCount = largeLogs.parallelStream()
                .map(ServerLogAnalytics::parseLog)
                .flatMap(Optional::stream)
                .filter(log -> log.level().equalsIgnoreCase("ERROR"))
                .count();

        long parallelEnd = System.nanoTime();


        System.out.println("Total log lines: " + largeLogs.size());

        System.out.println("Stream error count: " + streamCount);
        System.out.printf("Stream time: %.3f ms%n",
                (streamEnd - streamStart) / 1_000_000.0);

        System.out.println("Loop error count: " + loopCount);
        System.out.printf("Loop time: %.3f ms%n",
                (loopEnd - loopStart) / 1_000_000.0);

        System.out.println("Parallel error count: " + parallelCount);
        System.out.printf("Parallel time: %.3f ms%n",
                (parallelEnd - parallelStart) / 1_000_000.0);




        System.out.println("\nCOMPARISON RESULT");

        System.out.println("All three approaches produce the same result: "
                + (streamCount == loopCount && loopCount == parallelCount));

        System.out.println("Stream: Readable and suitable for data processing.");
        System.out.println("Loop: Easy to debug and gives explicit control.");
        System.out.println("Parallel Stream: Uses multiple threads for processing.");
    }
}
