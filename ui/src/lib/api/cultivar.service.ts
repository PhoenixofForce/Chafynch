import { api, mutate, unwrap } from './client';
import type { CultivarDto } from './gen/types';

function create(cultivar: string) {
	return mutate(api.POST('/cultivars', { params: { query: { name: cultivar } } }));
}

function getAll(query?: string): Promise<CultivarDto[]> {
	return unwrap(api.GET('/cultivars', { params: { query: { q: query } } }));
}

function update(cultivar: CultivarDto) {
	return mutate(
		api.PUT('/cultivars/{id}', {
			body: cultivar,
			params: { path: { id: cultivar.id! } }
		})
	);
}

function remove(id: number) {
	return mutate(api.DELETE('/cultivars/{id}', { params: { path: { id: id } } }));
}

export const cultivarService = {
	create,
	getAll,
	update,
	delete: remove
};
