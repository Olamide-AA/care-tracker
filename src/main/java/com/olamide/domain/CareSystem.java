package main.java.com.olamide.domain;

public class CareSystem {
    private List<Staff> staffs;
    private List<Resident> residents;

    public Staff login(String username, String password) throws InvalidCredentialException {
        for (Staff staff : staffs) {
            if (staff.getUsername().equals(username)) {
                if (staff.checkPassword(password)) {
                    return staff;
                }

            }

        }
        throw new InvalidCredentialException("Invalid username or password");

    }

    public void logout() {

    }
}
