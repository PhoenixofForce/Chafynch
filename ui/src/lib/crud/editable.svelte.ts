export class Editor<T extends { id: number }> {
	#draft = $state<T | undefined>(undefined);
	#isNew = $state(false);
	#pending = $state(false);

	async #run(func: () => void | Promise<void>) {
		this.#pending = true;
		try {
			await func();
		} finally {
			this.#pending = false;
		}
	}

	get draft() {
		return this.#draft;
	}

	get isNew() {
		return this.#isNew;
	}

	get isPending() {
		return this.#pending;
	}

	isEditing(t: T) {
		return this.#draft?.id === t.id;
	}

	editingAny() {
		return this.#draft !== undefined;
	}

	edit(t: T) {
		this.#draft = structuredClone(t);
		this.#isNew = false;
	}

	create(blank: T) {
		this.#draft = blank;
		this.#isNew = true;
	}

	cancel() {
		this.#draft = undefined;
		this.#isNew = false;
	}

	save(persist: (t: T, isNew: boolean) => void | Promise<void>) {
		return this.#run(async () => {
			if (!this.#draft) return;
			await persist(this.#draft, this.#isNew);
			this.#draft = undefined;
			this.#isNew = false;
		});
	}

	delete(t: T, persist: (t: T) => void | Promise<void>) {
		return this.#run(async () => {
			await persist(t);
		});
	}
}
