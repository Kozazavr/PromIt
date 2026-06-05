package models;

public class InputsDto {
    private final String number;
    private final String text;
    private final String password;
    private final String date;

    public InputsDto(String number, String text, String password, String date) {
        this.number = number;
        this.text = text;
        this.password = password;
        this.date = date;
    }

    public String getNumber() { return number; }
    public String getText() { return text; }
    public String getPassword() { return password; }
    public String getDate() {
        return date;
    }

}
