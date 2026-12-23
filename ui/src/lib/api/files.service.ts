import { api, unwrap } from './client';
import type { Image } from './gen/types';

function upload(file: File): Promise<Image> {
	return unwrap(
		api.POST('/files', {
			body: { file: file as unknown as string },
			bodySerializer: (body) => {
				const fd = new FormData();
				fd.append('file', body?.file as unknown as File);
				return fd;
			}
		})
	);
}

function list() {
	return unwrap(api.GET('/files'));
}

export const fileService = {
	upload,
	list
};
