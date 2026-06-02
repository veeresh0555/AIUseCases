# React + Vite

This template provides a minimal setup to get React working in Vite with HMR and some ESLint rules.

Create React 18 project (Vite)
npm create vite@latest chatbot-ui -- --template react
cd chatbot-ui
npm install
npm install axios
npm run dev

Currently, two official plugins are available:

- [@vitejs/plugin-react](https://github.com/vitejs/vite-plugin-react/blob/main/packages/plugin-react) uses [Oxc](https://oxc.rs)
- [@vitejs/plugin-react-swc](https://github.com/vitejs/vite-plugin-react/blob/main/packages/plugin-react-swc) uses [SWC](https://swc.rs/)

## React Compiler

The React Compiler is not enabled on this template because of its impact on dev & build performances. To add it, see [this documentation](https://react.dev/learn/react-compiler/installation).

## Expanding the ESLint configuration

If you are developing a production application, we recommend using TypeScript with type-aware lint rules enabled. Check out the [TS template](https://github.com/vitejs/vite/tree/main/packages/create-vite/template-react-ts) for information on how to integrate TypeScript and [`typescript-eslint`](https://typescript-eslint.io) in your project.


mkdir src\components
mkdir src\api





mkdir -p src/components src/api && echo "" > src/components/ChatBox.jsx && echo "" > src/components/MessageList.jsx && echo "" > src/components/MessageInput.jsx && echo "" > src/api/chatApi.js

rm -rf node_modules package-lock.json
npm cache clean --force
npm install

On Windows (PowerShell):
rmdir /s /q node_modules
del package-lock.json
npm cache clean --force
npm install
