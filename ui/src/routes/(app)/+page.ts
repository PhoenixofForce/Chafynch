import { fileService } from '$lib/api/files.service';
import { teaService } from '$lib/api/tea.service';
import { teaTypeService } from '$lib/api/teaType.service';

export async function load() {
	const teas = await teaService.getAll();
	const types = await teaTypeService.getAll();
	const files = await fileService.list();

	const countries = unique(teas.map((e) => e.originCountry).filter((e) => !!e));

	return { teas: teas.reverse().slice(0, 8), types, countries, files };
}

function unique<T>(array: T[]): T[] {
	return [...new Set(array)];
}
