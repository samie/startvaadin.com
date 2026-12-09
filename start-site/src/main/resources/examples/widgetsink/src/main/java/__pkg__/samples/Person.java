package {{package}}.samples;

import java.time.LocalDate;

public record Person(String name, String email, String country, LocalDate birthday, boolean active) {

}
