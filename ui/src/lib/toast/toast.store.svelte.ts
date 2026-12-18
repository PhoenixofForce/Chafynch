export type ToastKind = 'info' | 'success' | 'warning' | 'error';

export type Toast = {
	id: number;
	kind: ToastKind;
	message: string;
};

class ToastService {
	#nextId = 0;
	#toasts = $state<Toast[]>([]);
	#timers = new Map<number, ReturnType<typeof setTimeout>>();

	get values() {
		return this.#toasts;
	}

	show(kind: ToastKind, message: string) {
		const id = this.#nextId++;
		this.#toasts.push({ id, kind, message });
		this.#timers.set(
			id,
			setTimeout(() => this.dismiss(id), 4000)
		);
	}

	info(message: string) {
		this.show('info', message);
	}

	success(message: string) {
		this.show('success', message);
	}

	warning(message: string) {
		this.show('warning', message);
	}

	error(message: string) {
		this.show('error', message);
	}

	dismiss(id: number) {
		const timer = this.#timers.get(id);
		if (timer) {
			clearTimeout(timer);
			this.#timers.delete(id);
		}
		const index = this.#toasts.findIndex((e) => e.id === id);
		if (index >= 0) this.#toasts.splice(index, 1);
	}
}

export const toast = new ToastService();
