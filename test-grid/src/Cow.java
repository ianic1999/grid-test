


public class Cow {

    private long cowId;
    private String nickName;
    private Cow firstChild = null;
    private Cow siblingRight = null;
    private Cow siblingLeft = null;

    public Cow(long cowId, String nickName) {
        this.cowId = cowId;
        this.nickName = nickName;
    }

    public long getCowId() {
        return cowId;
    }

    public void setCowId(long cowId) {
        this.cowId = cowId;
    }

    public String getNickName() {
        return nickName;
    }

    public void setNickName(String nickName) {
        this.nickName = nickName;
    }

    public Cow getFirstChild() {
        return firstChild;
    }

    public void setFirstChild(Cow firstChild) {
        this.firstChild = firstChild;
    }

    public Cow getSiblingRight() {
        return siblingRight;
    }

    public void setSiblingRight(Cow siblingRight) {
        this.siblingRight = siblingRight;
    }

    public Cow getSiblingLeft() {
        return siblingLeft;
    }

    public void setSiblingLeft(Cow siblingLeft) {
        this.siblingLeft = siblingLeft;
    }

    @Override
    public String toString() {
        return "Cow{" +
                "cowId=" + cowId +
                ", nickName='" + nickName + '\'' +
                '}';
    }
}
