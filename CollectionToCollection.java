import java.util.Collection;
import java.util.Map;
import java.util.Objects;
import java.util.function.Function;
import java.util.function.Supplier;

public final class CollectionToCollection {

    private CollectionToCollection() {
    }

    public static <T, C extends Collection<T>> C convert(
            Collection<? extends T> input,
            Supplier<C> targetFactory) {
        Objects.requireNonNull(input, "input must not be null");
        C output = Objects.requireNonNull(targetFactory, "targetFactory must not be null").get();
        if (output == null) {
            throw new IllegalArgumentException("targetFactory must not return null");
        }
        output.addAll(input);
        return output;
    }

    public static <T, K, V, M extends Map<K, V>> M convert(
            Collection<? extends T> input,
            Function<? super T, ? extends K> keyMapper,
            Function<? super T, ? extends V> valueMapper,
            Supplier<M> targetFactory) {
        Objects.requireNonNull(input, "input must not be null");
        Objects.requireNonNull(keyMapper, "keyMapper must not be null");
        Objects.requireNonNull(valueMapper, "valueMapper must not be null");
        M output = Objects.requireNonNull(targetFactory, "targetFactory must not be null").get();
        if (output == null) {
            throw new IllegalArgumentException("targetFactory must not return null");
        }

        for (T item : input) {
            output.put(keyMapper.apply(item), valueMapper.apply(item));
        }
        return output;
    }
}
