package dev.drtheo.autojson.schema.base;

import dev.drtheo.autojson.adapter.JsonAdapter;
import dev.drtheo.autojson.adapter.JsonSerializationContext;

import java.lang.reflect.Type;

/**
 * One of the base implementations of the {@link Schema} class.
 * A schema used to serialize a class that wraps another object with its own schema.
 *
 * @param <T> the type this schema serializes.
 */
public non-sealed interface WrapperSchema<T, B> extends Schema<T> {

    @Override
    default <S> ObjectSchema<S> asObject() {
        return this.child().asObject();
    }

    @Override
    default <S> ArraySchema<S, ?> asArray() {
        return this.child().asArray();
    }

    @Override
    default <S> PrimitiveSchema<S> asPrimitive() {
        return this.child().asPrimitive();
    }

    @Override
    default byte type() {
        return SchemaType.WRAPPER;
    }

    /**
     * @return the type you're wrapping (same as {@link T}).
     */
    Type wrapping();

    /**
     * @param t the wrapped value.
     * @return The unwrapped {@link T} of type {@link B}.
     */
    B unwrap(T t);

    @Override
    default <To> JsonSerializationContext.Built serialize(JsonAdapter<Object, To> adapter, JsonSerializationContext ctx, T t) {
        Schema<B> schema = this.child();

        if (schema == null) {
            JsonSerializationContext.Primitive c = ctx.primitive();
            c.primitive$value(unwrap(t), wrapping(), null);

            return c.primitive$build();
        }

        return schema.serialize(adapter, ctx, unwrap(t));
    }

    /**
     * @param adapter the adapter used to deserialize this object.
     * @param t the object you're deserializing the data into.
     * @return The deserialized wrapped object.
     * @param <To> the type the adapter serializes to.
     */
    <To> T deserialize(JsonAdapter<Object, To> adapter, B t);

    /**
     * @return the child schema this wrapper schema wraps around.
     */
    Schema<B> child();
}
