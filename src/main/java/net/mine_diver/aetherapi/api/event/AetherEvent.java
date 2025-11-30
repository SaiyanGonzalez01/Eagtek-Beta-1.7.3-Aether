package net.mine_diver.aetherapi.api.event;

import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.function.Function;

public class AetherEvent<T> extends Event<T> {
	private T[] handlers;
	private final Class<T> type;
	private final Function<T[], T> eventFunc;
	public static AetherEvent<?>[] EVENTS = new AetherEvent[0];

	public AetherEvent(Class<T> type, Function<T[], T> eventFunc) {
		this.type = type;
		this.eventFunc = eventFunc;
		this.update();
		EVENTS = (AetherEvent[])Arrays.copyOf(EVENTS, EVENTS.length + 1);
		EVENTS[EVENTS.length - 1] = this;
	}

	public Class<T> getType() {
		return this.type;
	}

	void update() {
		if(this.handlers == null) {
			this.invoker = this.eventFunc.apply((T[]) Array.newInstance(this.type, 0));
		} else if(this.handlers.length == 1) {
			this.invoker = this.handlers[0];
		} else {
			this.invoker = this.eventFunc.apply(this.handlers);
		}

	}

	public void register(T listener) {
		if(this.handlers == null) {
			this.handlers = (T[]) Array.newInstance(this.type, 1);
			this.handlers[0] = listener;
		} else {
			this.handlers = Arrays.copyOf(this.handlers, this.handlers.length + 1);
			this.handlers[this.handlers.length - 1] = listener;
		}

		this.update();
	}
}
