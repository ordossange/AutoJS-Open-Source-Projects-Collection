export const fetchCache = 'force-no-store';
import Edit from "../../components/Edit/Edit";
import BackButton from "../../components/BackButton/BackButton";

export default async function UpdateAnuncio({ params }) {
    const id = params.id;

  return (
    <main>
      <div className="mt-12">
        <BackButton />
        <Edit anunciosId={id}/>
      </div>
    </main>
  );
}
