package itk;

import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;

public class FilterArray<T> {

    public T[] filterArray(T[] object, FilterInterface<T> filterInterface) {
        List<T> list = new ArrayList<>();
        Arrays.stream(object).forEach(x -> Optional.ofNullable(filterInterface.apply(x)).ifPresent(list::add));

        return list.toArray((T[]) Array.newInstance(object.getClass().getComponentType(), list.size()));
    }
}
