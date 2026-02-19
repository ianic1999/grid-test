import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class CowContainerTest {

    @Test
    void getCowById_whenParentCow_returnsParent() {
        Cow parent = new Cow(1, "Cow");
        CowContainer container = new CowContainer(parent);

        assertEquals(parent, container.getCowById(parent, 1));
    }

    @Test
    void getCowById_whenFirstChild_returnsExpectedResult() {
        Cow parent = new Cow(1, "Cow");
        Cow child = new Cow(2, "Child");
        parent.setFirstChild(child);
        CowContainer container = new CowContainer(parent);

        assertEquals(child, container.getCowById(parent, 2));
    }

    @Test
    void getCowById_whenNotFirstChild_returnsExpectedResult() {
        Cow parent = new Cow(1, "Cow");
        Cow child1 = new Cow(2, "Child1");
        Cow child2 = new Cow(3, "Child2");
        parent.setFirstChild(child1);
        child1.setSiblingRight(child2);
        child2.setSiblingLeft(child1);
        CowContainer container = new CowContainer(parent);

        assertEquals(child2, container.getCowById(parent, 3));
    }

    @Test
    void getCowById_whenNotCowWithId_returnsNull() {
        Cow parent = new Cow(1, "Cow");
        Cow child1 = new Cow(2, "Child1");
        Cow child2 = new Cow(3, "Child2");
        parent.setFirstChild(child1);
        child1.setSiblingRight(child2);
        child2.setSiblingLeft(child1);
        CowContainer container = new CowContainer(parent);

        assertNull(container.getCowById(parent, 4));
    }

    @Test
    void getParentCowByChildId_whenFirstChild_returnsExpectedResult() {
        Cow parent = new Cow(1, "Cow");
        Cow child = new Cow(2, "Child");
        parent.setFirstChild(child);
        CowContainer container = new CowContainer(parent);

        assertEquals(parent, container.getParentCowByChildId(parent, 2));
    }

    @Test
    void getParentCowByChildId_whenNotFirstChild_returnsExpectedResult() {
        Cow parent = new Cow(1, "Cow");
        Cow child1 = new Cow(2, "Child1");
        Cow child2 = new Cow(3, "Child2");
        parent.setFirstChild(child1);
        child1.setSiblingRight(child2);
        child2.setSiblingLeft(child1);
        CowContainer container = new CowContainer(parent);

        assertEquals(parent, container.getParentCowByChildId(parent, 3));
    }

    @Test
    void getParentCowByChildId_whenNotCowWithId_returnsNull() {
        Cow parent = new Cow(1, "Cow");
        Cow child1 = new Cow(2, "Child1");
        Cow child2 = new Cow(3, "Child2");
        parent.setFirstChild(child1);
        child1.setSiblingRight(child2);
        child2.setSiblingLeft(child1);
        CowContainer container = new CowContainer(parent);

        assertNull(container.getParentCowByChildId(parent, 4));
    }

    @Test
    void giveBirth_whenFirstChildForParent_expectedResult() {
        Cow parent = new Cow(1, "Cow");
        CowContainer container = new CowContainer(parent);

        container.giveBirth(1, 2, "Child");

        assertEquals(2, parent.getFirstChild().getCowId());
        assertEquals("Child", parent.getFirstChild().getNickName());
    }

    @Test
    void giveBirth_whenNotFirstChildForParent_expectedResult() {
        Cow parent = new Cow(1, "Cow");
        Cow child1 = new Cow(2, "Child1");
        parent.setFirstChild(child1);
        CowContainer container = new CowContainer(parent);

        container.giveBirth(1, 3, "Child2");

        assertEquals(2, parent.getFirstChild().getCowId());
        assertEquals(3, parent.getFirstChild().getSiblingRight().getCowId());
        assertEquals("Child2", parent.getFirstChild().getSiblingRight().getNickName());
    }

    @Test
    void giveBirth_whenParentIsNotFirstChild_expectedResult() {
        Cow parent = new Cow(1, "Cow");
        Cow child1 = new Cow(2, "Child1");
        Cow child2 = new Cow(3, "Child2");
        child1.setSiblingRight(child2);
        child2.setSiblingLeft(child1);
        parent.setFirstChild(child1);
        CowContainer container = new CowContainer(parent);

        container.giveBirth(3, 4, "Child4");

        assertEquals(4, parent.getFirstChild().getSiblingRight().getFirstChild().getCowId());
        assertEquals("Child4", parent.getFirstChild().getSiblingRight().getFirstChild().getNickName());
    }

    @Test
    void endLifeSpan_whenFirstChild_expectedResult() {
        Cow parent = new Cow(1, "Cow");
        Cow child1 = new Cow(2, "Child1");
        parent.setFirstChild(child1);
        CowContainer container = new CowContainer(parent);

        container.endLifeSpan(2);

        assertNull(parent.getFirstChild());
    }

    @Test
    void endLifeSpan_whenNotFirstChild_expectedResult() {
        Cow parent = new Cow(1, "Cow");
        Cow child1 = new Cow(2, "Child1");
        Cow child2 = new Cow(3, "Child2");
        child1.setSiblingRight(child2);
        child2.setSiblingLeft(child1);
        parent.setFirstChild(child1);
        CowContainer container = new CowContainer(parent);

        container.endLifeSpan(2);

        assertEquals(child2, parent.getFirstChild());
        assertNull(child2.getSiblingLeft());
    }
}
