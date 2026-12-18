import { api, mutate, unwrap } from './client';
import type { ExtractionProfile, ExtractionResult } from './gen/types';

function getAll(): Promise<ExtractionProfile[]> {
	return unwrap(api.GET('/extract/all'));
}

function create(extractionProfile: ExtractionProfile) {
	return mutate(api.POST('/extract', { body: extractionProfile }));
}

function update(extractionProfile: ExtractionProfile) {
	return mutate(
		api.PUT('/extract/{id}', {
			body: extractionProfile,
			params: { path: { id: extractionProfile.id } }
		})
	);
}

function deleteProfile(extractionProfile: ExtractionProfile) {
	return mutate(
		api.DELETE('/extract/{id}', {
			params: { path: { id: extractionProfile.id } }
		})
	);
}

function extract(url: string): Promise<ExtractionResult> {
	return unwrap(api.GET('/extract', { params: { query: { url } } }));
}

function extractWithProfile(url: string, profile: ExtractionProfile): Promise<ExtractionResult> {
	return unwrap(api.POST('/extract/test', { params: { query: { url } }, body: profile }));
}

export const extractionService = {
	getAll,
	create,
	update,
	delete: deleteProfile,
	extract,
	extractWithProfile
};
