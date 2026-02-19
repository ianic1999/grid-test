


public class CowContainer {

    private final Cow parent;

    public CowContainer(Cow parent) {
        this.parent = parent;
    }

    Cow getCowById(Cow cow, long parentCowId) {
        if (cow.getCowId() == parentCowId)
            return cow;
        if (cow.getSiblingRight() != null)
            return getCowById(cow.getSiblingRight(), parentCowId);
        if (cow.getFirstChild() != null)
            return getCowById(cow.getFirstChild(), parentCowId);
        return null;
    }

    Cow getParentCowByChildId(Cow parent, long childCowId) {
        Cow firstChild = parent.getFirstChild();
        while (firstChild != null && firstChild.getCowId() != childCowId)
            firstChild = firstChild.getSiblingRight();
        if (firstChild != null)
            return parent;
        else if (parent.getSiblingRight() != null)
            return getParentCowByChildId(parent.getSiblingRight(), childCowId);
        else if (parent.getFirstChild() != null)
            return getParentCowByChildId(parent.getFirstChild(), childCowId);
        else
            return null;
    }

    public void giveBirth(long parentCowId, long childCowId, String childNickName) {
        Cow childCow = new Cow(childCowId, childNickName);
        Cow parentCow = getCowById(this.parent, parentCowId);
        if (parentCow.getFirstChild() == null) {
            parentCow.setFirstChild(childCow);
        } else {
            Cow firstChild = parentCow.getFirstChild();
            while (firstChild.getSiblingRight() != null)
                firstChild = firstChild.getSiblingRight();
            childCow.setSiblingLeft(firstChild);
            firstChild.setSiblingRight(childCow);
        }
    }

    public void endLifeSpan(long cowId) {
        if (this.parent.getCowId() == cowId)
            return;
        Cow cow = getCowById(this.parent, cowId);
        Cow parentCow = getParentCowByChildId(this.parent, cowId);
        if (!cow.equals(parentCow.getFirstChild())) {
            Cow leftSibling = parentCow.getFirstChild();
            while (leftSibling.getSiblingRight() != cow)
                leftSibling = leftSibling.getSiblingRight();
            leftSibling.setSiblingRight(cow.getSiblingRight());
            cow.getSiblingRight().setSiblingLeft(leftSibling);
        } else {
            parentCow.setFirstChild(cow.getSiblingRight());
            if (cow.getSiblingRight() != null)
                cow.getSiblingRight().setSiblingLeft(null);
        }

        Cow parentToGiveChildren = cow.getSiblingLeft() != null ? cow.getSiblingLeft()
                : cow.getSiblingRight() != null ? cow.getSiblingRight()
                : parentCow;
        if (parentToGiveChildren.getFirstChild() == null)
            parentToGiveChildren.setFirstChild(cow.getFirstChild());
        else {
            Cow child = parentToGiveChildren.getFirstChild();
            while (child.getSiblingRight() != null)
                child = child.getSiblingRight();
            child.setSiblingRight(cow.getFirstChild());
            cow.getFirstChild().setSiblingLeft(child);
        }
    }

    private void printChildren(Cow cow, int hierarchy) {
        if (cow == null)
            return;
        System.out.println();
        for (int i=0; i<hierarchy; i++) System.out.print("\t");
        System.out.print("|");
        Cow parent = cow;
        while (parent != null) {
            Cow child = parent.getFirstChild();
            while (child != null) {
                System.out.print(child + ", ");
                child = child.getSiblingRight();
            }
            System.out.print("|");
            parent = parent.getSiblingRight();
        }
        printChildren(cow.getFirstChild(), hierarchy + 1);
    }

    public void printFarm() {
        System.out.print("|" + this.parent + "|");
        printChildren(this.parent, 1);
    }
}
