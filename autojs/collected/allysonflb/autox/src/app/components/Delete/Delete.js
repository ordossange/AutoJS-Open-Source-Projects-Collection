'use client'
export const fetchCache = 'force-no-store';

import { useRouter } from "next/navigation"
import { Trash2 } from "lucide-react"


export default function DeleteAnuncio({anunciosId}) {
    const router = useRouter()

    async function handleClick() {
        try{
            await fetch(`/api/post/${anunciosId}`, {
                method: "DELETE"
            })
            router.refresh()
        } catch (error) {
            console.error(error)
        }
    }
        

    return (
        <button onClick={handleClick}
        className="bg-red-600 hover:bg-red-700 text-white py-3 px-3 rounded-lg mt-2 -ml-2"
        >
        <Trash2 />
        </button>
    )
}