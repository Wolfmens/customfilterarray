package itk;

public class StringsFilter implements FilterInterface<String> {

    @Override
    public String apply(String object) {
        return object.equals("Abc") ? object : null;
    }
}
