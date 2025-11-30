package net.mine_diver.aetherapi.api.event;

public abstract class Event<T> {
	protected T invoker;

	public T getInvoker() {
		return this.invoker;
	}

	public abstract void register(T var1);
}
