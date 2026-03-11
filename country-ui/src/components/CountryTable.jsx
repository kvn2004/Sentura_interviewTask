import React from "react";

export default function CountryTable({ countries, onSelect }) {
  return (
    <table className="min-w-full border-collapse border border-gray-300">
      <thead>
        <tr className="bg-gray-200">
          <th className="border p-2">Flag</th>
          <th className="border p-2">Name</th>
          <th className="border p-2">Capital</th>
          <th className="border p-2">Region</th>
          <th className="border p-2">Population</th>
        </tr>
      </thead>
      <tbody>
        {countries.map((c, i) => (
          <tr
            key={i}
            className="hover:bg-gray-100 cursor-pointer"
            onClick={() => onSelect(c)}
          >
            <td className="border p-2">
              <img src={c.flag} alt="flag" className="w-10 h-6" />
            </td>
            <td className="border p-2">{c.name}</td>
            <td className="border p-2">{c.capital}</td>
            <td className="border p-2">{c.region}</td>
            <td className="border p-2">{c.population.toLocaleString()}</td>
          </tr>
        ))}
      </tbody>
    </table>
  );
}