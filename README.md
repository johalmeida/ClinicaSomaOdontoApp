
# Clinica Soma Odonto App (Android)

App simples para **agendamentos** e **cadastro de pacientes** em Kotlin + Firebase.

## Como rodar
1. Abra no Android Studio (Giraffe+).
2. Substitua `app/google-services.json` pelo arquivo do seu projeto Firebase.
3. Execute no emulador/dispositivo.

## Estrutura
- Login -> Main
- Pacientes: adicionar/listar (Firestore: `patients`)
- Agendamentos: adicionar/listar (Firestore: `appointments`)

## Publicação no GitHub
```bash
git init
git add .
git commit -m "Inicial - Soma Odonto App"
git branch -M main
git remote add origin https://github.com/SEU_USUARIO/ClinicaSomaOdontoApp.git
git push -u origin main
```
