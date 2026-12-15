package model;

import java.util.Objects;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;

public class Tag
{
    private final String tag;

    @JsonCreator
    public Tag(@JsonProperty("tag") String tag)
    {
        if (tag == null || tag.trim().isEmpty())
        {
            throw new IllegalArgumentException(
                "A tag must have a name");
        }

        this.tag = tag.trim();
    }

    public String getTag()
    {
        return tag;
    }

    @Override
    public boolean equals(Object obj)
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

        return tag.equalsIgnoreCase(other.tag);
    }

    @Override
    public int hashCode()
    {
        return Objects.hash(tag.toLowerCase());
    }

    @Override
    public String toString()
    {
        return tag;
    }
}