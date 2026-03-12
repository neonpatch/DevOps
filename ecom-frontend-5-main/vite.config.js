import { defineConfig } from 'vite'
import react from '@vitejs/plugin-react-swc'

export default defineConfig({
  plugins: [react()],
  server: {
    host: true,
    port: 5173,
    strictPort: true,
    allowedHosts: "all"
  },
  base: "/",
})


/*import { defineConfig } from 'vite'
import react from '@vitejs/plugin-react-swc'

export default defineConfig({
  plugins: [react()],
  server: {
    host: '0.0.0.0',
    port: 5173,
    strictPort: true,
    allowedHosts: ["ecommerce.local"]   // 👈 add this
  },
  base: "./",
})*/



/*import { defineConfig } from 'vite'
import react from '@vitejs/plugin-react-swc'

export default defineConfig({
  plugins: [react()],
  server: {
    host: '0.0.0.0',
    port: 5173,
    strictPort: true
  },
  // ✅ Add this line for SPA routing inside Docker
  base: "./",
})*/


//import { defineConfig } from 'vite'
//import react from '@vitejs/plugin-react-swc'

// https://vitejs.dev/config/
//export default defineConfig({
//  plugins: [react()],
//})
