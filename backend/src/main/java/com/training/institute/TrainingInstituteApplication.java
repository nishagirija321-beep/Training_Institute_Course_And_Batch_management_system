package com.training.institute;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.io.IOException;
import java.nio.file.*;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Stream;

@SpringBootApplication
public class TrainingInstituteApplication {

    public static void main(String[] args) {
        buildAndInstallAngularFrontend();
        SpringApplication.run(TrainingInstituteApplication.class, args);
    }

    // Build Angular automatically so the complete system starts with
    // only: mvn spring-boot:run (run it from the backend folder).
    private static void buildAndInstallAngularFrontend() {
        Path backendDir = Path.of("").toAbsolutePath().normalize();
        Path frontendDir = backendDir.resolve("../frontend").normalize();

        if (!Files.isDirectory(frontendDir.resolve("src"))) {
            throw new IllegalStateException(
                "Angular frontend folder not found. Run 'mvn spring-boot:run' from the backend folder."
            );
        }

        String npm = System.getProperty("os.name").toLowerCase().contains("win")
            ? "npm.cmd" : "npm";

        try {
            System.out.println("\n=== Preparing Angular frontend ===");
            runCommand(List.of(npm, "install", "--no-audit", "--no-fund"), frontendDir);
            runCommand(List.of(npm, "run", "build", "--", "--configuration", "production"), frontendDir);

            Path builtFrontend = frontendDir.resolve("dist/training-institute-ui/browser");
            if (!Files.isDirectory(builtFrontend) || !Files.exists(builtFrontend.resolve("index.html"))) {
                throw new IllegalStateException(
                    "Angular build output not found at frontend/dist/training-institute-ui/browser."
                );
            }

            Path staticDir = backendDir.resolve("target/classes/static");
            deleteDirectory(staticDir);
            Files.createDirectories(staticDir);

            try (Stream<Path> paths = Files.walk(builtFrontend)) {
                for (Path source : paths.toList()) {
                    Path destination = staticDir.resolve(builtFrontend.relativize(source).toString());
                    if (Files.isDirectory(source)) {
                        Files.createDirectories(destination);
                    } else {
                        Files.createDirectories(destination.getParent());
                        Files.copy(source, destination, StandardCopyOption.REPLACE_EXISTING);
                    }
                }
            }

            System.out.println("=== Angular frontend is ready at http://localhost:8080 ===\n");
        } catch (IOException e) {
            throw new IllegalStateException(
                "Could not run npm. Install Node.js LTS and make sure npm is on PATH.", e
            );
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            throw new IllegalStateException("Angular build was interrupted.", e);
        }
    }

    private static void runCommand(List<String> command, Path workingDirectory)
            throws IOException, InterruptedException {
        System.out.println("> " + String.join(" ", command));
        int exitCode = new ProcessBuilder(command)
            .directory(workingDirectory.toFile())
            .inheritIO()
            .start()
            .waitFor();

        if (exitCode != 0) {
            throw new IllegalStateException(
                "Command failed with exit code " + exitCode + ": " + String.join(" ", command)
            );
        }
    }

    private static void deleteDirectory(Path directory) throws IOException {
        if (!Files.exists(directory)) return;
        try (Stream<Path> paths = Files.walk(directory)) {
            for (Path path : paths.sorted(Comparator.reverseOrder()).toList()) {
                Files.deleteIfExists(path);
            }
        }
    }
}
