
import axios from 'axios'

const BORROWER = import.meta.env.VITE_API_BORROWER || 'http://localhost:8081'
const LOAN = import.meta.env.VITE_API_LOAN || 'http://localhost:8083'
const PAYMENT = import.meta.env.VITE_API_PAYMENT || 'http://localhost:8084'
const DEMO_JWT = import.meta.env.VITE_DEMO_JWT || 'demo-token'

export const apiBorrower = axios.create({ baseURL: BORROWER })
export const apiLoan = axios.create({ baseURL: LOAN })
export const apiPayment = axios.create({ baseURL: PAYMENT })

// Attach demo bearer token
for (const c of [apiBorrower, apiLoan, apiPayment]) {
  c.interceptors.request.use(cfg => {
    cfg.headers = cfg.headers || {}
    cfg.headers['Authorization'] = `Bearer ${DEMO_JWT}`
    return cfg
  })
}
