import Checkout from "./checkout";
import Edit from "./edit";
import Preview from "./Preview";
import Management from "./queue";
import Status from "./status";
import Upload from "./Upload";
import { ErrorPage } from "./error";
import { Route, Routes } from "react-router-dom";
import Admin from "./admin";
import { ErrorBoundary } from "react-error-boundary";

function App() {
  return (
    <>
      <ErrorBoundary FallbackComponent={ErrorPage}>
        <Routes>
          <Route path="/" element={<Upload />} />
          <Route path="/edit" element={<Edit />} />
          <Route path="/preview" element={<Preview />} />
          <Route path="/pay" element={<Checkout />} />
          <Route path="/status" element={<Status />} />
          <Route path="/queue" element={<Management />} />
          <Route path="/error" element={<ErrorPage />} />
          <Route path="/admin" element={<Admin />} />
        </Routes>
      </ErrorBoundary>
    </>
  );
}

export default App;
