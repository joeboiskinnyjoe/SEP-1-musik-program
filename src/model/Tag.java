package model;
import java.util.Objects;
public class Tag
{
    private final String name;

    public Tag(String name)
    {
        if (name == null || name.trim().isEmpty())
        {
            throw new IllegalArgumentException("A tag must have a name");
        }
        this.name = name.trim();
    }

    public String getName()
    {
        return name;
    }

    @Override public boolean equals(Object obj)
    {
        if (this == obj)
        {
            return true;
        }
        if (!(obj instanceof Tag))
        {
            return false;
        }
        Tag other = (Tag) obj;
        return name.equalsIgnoreCase(other.name);
    }

    @Override public int hashCode()
    {
        return Objects.hash(name.toLowerCase());
    }

    @Override public String toString()
    {
        return name;
    }
}
