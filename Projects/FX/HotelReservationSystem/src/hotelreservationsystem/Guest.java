package hotelreservationsystem;

// Model class representing a row in hotel_guests for TableView
public class Guest {

    private int guestId;
    private String guestName;
    private String phone;
    private String gender;
    private String isVip;

    public Guest(int guestId, String guestName, String phone, String gender, String isVip) {
        this.guestId = guestId;
        this.guestName = guestName;
        this.phone = phone;
        this.gender = gender;
        this.isVip = isVip;
    }

    public int getGuestId() {
        return guestId;
    }

    public void setGuestId(int guestId) {
        this.guestId = guestId;
    }

    public String getGuestName() {
        return guestName;
    }

    public void setGuestName(String guestName) {
        this.guestName = guestName;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getGender() {
        return gender;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public String getIsVip() {
        return isVip;
    }

    public void setIsVip(String isVip) {
        this.isVip = isVip;
    }
}
