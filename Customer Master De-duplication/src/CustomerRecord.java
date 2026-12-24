public record CustomerRecord(String email) {

    public CustomerRecord {
        email = StringUtil.normalize(email);
    }
}