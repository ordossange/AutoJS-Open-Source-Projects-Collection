'use client'

import { ChevronsLeft } from "lucide-react"
import { useRouter } from "next/navigation"

const BackButton = () => {
    const router = useRouter()
    return (
        <button onClick={() => router.back()}
        className=" ml-6 mb-12 flex"
        >
        <ChevronsLeft /> Voltar
        </button>
    )
}

export default BackButton;