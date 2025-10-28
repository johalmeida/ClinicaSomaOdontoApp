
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

# 🦷 Clinica Soma Odonto App

Aplicativo Android desenvolvido como projeto de extensão no curso de **Análise e Desenvolvimento de Sistemas – Unifacid Wyden**.  
O sistema foi criado para otimizar a **gestão de agendamentos e cadastros de pacientes** na **Clínica Soma Odonto**, em Teresina–PI.

---

## 📱 Funcionalidades

- **Login de usuários (Firebase Authentication)**
- **Cadastro de pacientes** com nome e telefone
- **Listagem de pacientes cadastrados**
- **Agendamento de consultas** com data, hora e tipo de procedimento
- **Visualização de agendamentos do dia**
- **Integração com Firebase Firestore** para armazenamento dos dados
- Interface simples e intuitiva, desenvolvida com **Kotlin + ViewBinding**

---

## 🧩 Tecnologias Utilizadas

| Categoria | Tecnologias |
|------------|-------------|
| Linguagem de programação | Kotlin |
| IDE | Android Studio |
| Banco de dados | Firebase Firestore |
| Autenticação | Firebase Auth |
| Layouts | XML com ViewBinding |
| Controle de versão | Git e GitHub |

---

## 🖼️ Telas do Aplicativo

### 👥 Pacientes Cadastrados
Mostra a lista de pacientes registrados na clínica, com nome e telefone.  
Permite adicionar novos registros e visualizar dados salvos no Firestore.  

![Pacientes](mockups_realistic_v2/pacientes_real.png)

---

### 📅 Agendamentos
Apresenta os atendimentos marcados, com horário, nome do paciente e tipo de procedimento.  
Exemplo: limpeza dental, avaliação clínica, clareamento dental.  

![Agendamentos](mockups_realistic_v2/agendamentos_real.png)

---

### 🏠 Menu Principal
Tela inicial do aplicativo, com acesso rápido às seções: **Pacientes**, **Agendamentos**, **Relatórios** e **Configurações**.  

![Menu](mockups_realistic_v2/menu_real.png)

---

## 🚀 Como Executar o Projeto

1. Clone este repositório:
   ```bash
   git clone https://github.com/SEU_USUARIO/ClinicaSomaOdontoApp.git

