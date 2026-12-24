public final class Customer implements Verified {

    private final String email;

    public Customer(String email) {
        this.email = StringUtil.normalize(email);
    }

    public String getEmail() {
        return email;
    }

    @Override
    public boolean equals(Object obj) {

        if (this == obj) {
            return true;
        }

        if (!(obj instanceof Customer)) {
            return false;
        }

        Customer other = (Customer) obj;

        return email.equals(other.email);
    }

    @Override
    public int hashCode() {
        return email.hashCode();
    }

    @Override
    public String toString() {
        return "Customer: " + email;
    }
}