import { api, mutate, unwrap } from './client';
import type { TeaDTO } from './gen/types';

function create(tea: TeaDTO) {
	return mutate(api.POST('/teas', { body: tea }));
}

function getAll() {
	return unwrap(api.GET('/teas'));
}

function getById(id: number) {
	return unwrap(api.GET('/teas/{id}', { params: { path: { id: id } } }));
}

function update(tea: TeaDTO) {
	return mutate(
		api.PUT('/teas/{id}', {
			body: tea,
			params: { path: { id: tea.id! } }
		})
	);
}

function remove(id: number) {
	return mutate(api.DELETE('/teas/{id}', { params: { path: { id: id } } }));
}

export const teaService = {
	create,
	getAll,
	getById,
	update,
	delete: remove
};
