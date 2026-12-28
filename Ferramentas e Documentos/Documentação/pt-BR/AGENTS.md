# Instruções para agentes do repositório

A documentação Markdown pública deve ser escrita em inglês e apresentar no topo um link destacado para sua versão em português, organizada modularmente em `Doc and Tools (Also some Scripts)/Documentação/pt-BR/`. Preserve exemplos, evidências, referências e identificadores técnicos ao traduzir. Mantenha os dois idiomas e seus links atualizados quando a documentação mudar.

No GitHub, somente o GameServer GameForge e os serviços compartilhados necessários são públicos. GameServer Remake, Battle Royale e Aion Emulator Generator são desenvolvidos apenas localmente; não adicione nem publique seus arquivos privados. Os diretórios de Remake e Battle Royale mantêm apenas seus respectivos READMEs públicos. Regras `.gitignore` não deixam de rastrear arquivos já indexados por si só.

Para solicitações envolvendo REA, Ghidra, inspeção binária, descompilação, strings, procedimentos, referências cruzadas, extração de PAK ou conclusões anteriores de engenharia reversa:

1. Leia primeiro `Doc and Tools (Also some Scripts)/REVERSE_ENGINEERING_KNOWLEDGE_BASE/MASTER_INDEX.md`, `KNOWLEDGE_CATALOG.json` e `ANALYSIS_POLICIES.md`.
2. Pesquise a base com `tools/re_knowledge.py query`, utilizando sistema, hash, função/endereço, string, procedimento e termos da tarefa conforme aplicável.
3. Execute `cache-check` com o caminho do artefato atual e o perfil exato da operação antes de pedir trabalho equivalente ao REA/Ghidra. Reutilize evidências correspondentes e solicite apenas operações complementares ausentes.
4. Nunca identifique um binário apenas pelo nome: verifique SHA-256 e versão, configuração, programa/projeto, função/endereço e parâmetros relevantes.
5. Após novo trabalho REA, exporte o pacote de evidências e importe-o com `ingest-rea`. Após o pipeline de engenharia reversa do gerador, sincronize resultados persistidos com `migrate-generator`. Atualize notas de sistema quando houver conclusões além das evidências brutas.
6. Preserve projetos Ghidra e evidências anteriores. Marque hashes alterados como `STALE` somente no escopo do binário; não apague resultados antigos nem invalide sistemas não relacionados.

Não inicie nova investigação binária antes dessas consultas. Tarefas exclusivamente de código-fonte que não dependem de binários distribuídos podem usar análise normal sem REA.
