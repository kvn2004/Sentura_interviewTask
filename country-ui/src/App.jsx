import { useState, useEffect } from "react";
import { getCountries, searchCountries } from "./api";
import CountryTable from "./components/CountryTable";
import CountryModal from "./components/CountryModal";

function App() {
  const [countries, setCountries] = useState([]);
  const [search, setSearch] = useState("");
  const [selectedCountry, setSelectedCountry] = useState(null);

  useEffect(() => {
    fetchCountries();
  }, []);

  const fetchCountries = async () => {
    try {
      const res = await getCountries();
      setCountries(res.data);
    } catch (err) {
      console.error(err);
    }
  };

  const handleSearch = async (e) => {
    const value = e.target.value;
    setSearch(value);

    if (!value) {
      fetchCountries();
    } else {
      try {
        const res = await searchCountries(value);
        setCountries(res.data);
      } catch (err) {
        console.error(err);
      }
    }
  };

  return (
    <div className="container mx-auto p-4">
      <h1 className="text-2xl font-bold mb-4">Countries</h1>

      <input
        type="text"
        placeholder="Search country..."
        value={search}
        onChange={handleSearch}
        className="border p-2 w-full mb-4 rounded"
      />

      <CountryTable countries={countries} onSelect={setSelectedCountry} />

      <CountryModal
        country={selectedCountry}
        onClose={() => setSelectedCountry(null)}
      />
    </div>
  );
}

export default App;