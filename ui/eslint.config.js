import prettier from 'eslint-config-prettier';
import path from 'node:path';
import { includeIgnoreFile } from '@eslint/compat';
import js from '@eslint/js';
import svelte from 'eslint-plugin-svelte';
import { defineConfig } from 'eslint/config';
import globals from 'globals';
import ts from 'typescript-eslint';
import svelteConfig from './svelte.config.js';

const gitignorePath = path.resolve(import.meta.dirname, '.gitignore');

const noFactoryWithGetters = {
	selector: 'ReturnStatement > ObjectExpression > Property[kind="get"]',
	message: 'Use a class with $state fields instead of a factory function returning getters.'
};

const noSingletonOutsideStore = {
	selector: 'ExportNamedDeclaration > VariableDeclaration > VariableDeclarator > NewExpression',
	message: 'Exported singletons belong in a *.store.svelte.ts file.'
};

export default defineConfig(
	includeIgnoreFile(gitignorePath),
	js.configs.recommended,
	ts.configs.recommended,
	svelte.configs.recommended,
	prettier,
	svelte.configs.prettier,
	{
		languageOptions: { globals: { ...globals.browser, ...globals.node } },
		rules: {
			// typescript-eslint strongly recommend that you do not use the no-undef lint rule on TypeScript projects.
			// see: https://typescript-eslint.io/troubleshooting/faqs/eslint/#i-get-errors-from-the-no-undef-rule-about-global-variables-not-being-defined-even-though-there-are-no-typescript-errors
			'no-undef': 'off',
			'@typescript-eslint/no-unused-vars': ['error', { ignoreRestSiblings: true }],
			'svelte/sort-attributes': 'warn',
			'max-depth': ['error', 4]
		}
	},
	{
		files: ['**/*.svelte', '**/*.svelte.ts', '**/*.svelte.js'],
		languageOptions: {
			parserOptions: {
				projectService: true,
				extraFileExtensions: ['.svelte'],
				parser: ts.parser,
				svelteConfig
			}
		}
	},
	{
		// Rune modules: classes instead of getter factories, singletons only in *.store.svelte.ts.
		// Both selectors live in one rule entry, because a later config would replace the rule, not merge it.
		files: ['**/*.svelte.ts'],
		ignores: ['**/*.store.svelte.ts'],
		rules: {
			'no-restricted-syntax': ['error', noFactoryWithGetters, noSingletonOutsideStore]
		}
	},
	{
		files: ['**/*.store.svelte.ts'],
		rules: {
			'no-restricted-syntax': ['error', noFactoryWithGetters]
		}
	},
	{
		// Components go through the services in $lib/api, never the raw client.
		files: ['src/**/*.ts', 'src/**/*.svelte'],
		ignores: ['src/lib/api/**'],
		rules: {
			'no-restricted-imports': [
				'error',
				{
					patterns: [
						{
							group: ['$lib/api/client', '**/api/client'],
							message: 'Use a service from $lib/api instead of the raw client.'
						}
					]
				}
			]
		}
	}
);
