
import { useMutation, useQuery, useQueryClient } from '@tanstack/react-query'
import { apiBorrower, apiLoan } from '../lib/api'
import { useState } from 'react'

export default function App(){
  const qc = useQueryClient()
  const [name, setName] = useState('Alice Applicant')
  const [email, setEmail] = useState('alice@example.com')
  const [ssn, setSsn] = useState('***-**-1234')
  const [principal, setPrincipal] = useState(5000)
  const [borrowerId, setBorrowerId] = useState<number | null>(null)

  const borrowersQ = useQuery({
    queryKey: ['borrowers'],
    queryFn: async () => (await apiBorrower.get('/api/borrowers')).data
  })

  const loansQ = useQuery({
    queryKey: ['loans'],
    queryFn: async () => (await apiLoan.get('/api/loans')).data
  })

  const createBorrower = useMutation({
    mutationFn: async () => (await apiBorrower.post('/api/borrowers', { name, email, ssnMasked: ssn })).data,
    onSuccess: (data) => { qc.invalidateQueries({queryKey:['borrowers']}); setBorrowerId(data.id) }
  })

  const createLoan = useMutation({
    mutationFn: async () => (await apiLoan.post('/api/loans', { borrowerId, principal })).data,
    onSuccess: () => qc.invalidateQueries({queryKey:['loans']})
  })

  return (
    <div className="max-w-3xl mx-auto p-6 space-y-8">
      <h1 className="text-3xl font-bold">Loan Management</h1>
      <section className="p-4 rounded-xl border">
        <h2 className="font-semibold mb-2">1) Create Borrower</h2>
        <div className="grid grid-cols-3 gap-2">
          <input className="border p-2 rounded" value={name} onChange={e=>setName(e.target.value)} placeholder="Name"/>
          <input className="border p-2 rounded" value={email} onChange={e=>setEmail(e.target.value)} placeholder="Email"/>
          <input className="border p-2 rounded" value={ssn} onChange={e=>setSsn(e.target.value)} placeholder="SSN (masked)"/>
        </div>
        <button className="mt-3 px-3 py-2 rounded bg-black text-white" onClick={()=>createBorrower.mutate()}>
          Create Borrower
        </button>
        {borrowerId && <p className="text-sm mt-2">Selected Borrower ID: {borrowerId}</p>}
        <div className="mt-4">
          <h3 className="font-semibold">Borrowers</h3>
          <pre className="text-xs bg-gray-50 p-2 rounded overflow-auto">{JSON.stringify(borrowersQ.data, null, 2)}</pre>
        </div>
      </section>

      <section className="p-4 rounded-xl border">
        <h2 className="font-semibold mb-2">2) Create Loan</h2>
        <div className="grid grid-cols-2 gap-2">
          <input className="border p-2 rounded" type="number" value={principal}
                 onChange={e=>setPrincipal(parseInt(e.target.value))} placeholder="Principal"/>
          <input className="border p-2 rounded" value={borrowerId ?? ''} onChange={e=>setBorrowerId(parseInt(e.target.value))} placeholder="Borrower ID"/>
        </div>
        <button className="mt-3 px-3 py-2 rounded bg-black text-white" onClick={()=>createLoan.mutate()}>
          Create Loan
        </button>
        <div className="mt-4">
          <h3 className="font-semibold">Loans</h3>
          <pre className="text-xs bg-gray-50 p-2 rounded overflow-auto">{JSON.stringify(loansQ.data, null, 2)}</pre>
        </div>
      </section>
    </div>
  )
}
