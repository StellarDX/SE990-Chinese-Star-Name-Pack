// Object * pi. Vir  ---  Spectroscopic Binary  ---  OID=@1885851   (@@38740,10)  ---  coobox=13962 
// Object types: Spectroscopic Binary,Variable Star,Near-IR Source (λ < 3 µm),Star,Infra-Red Source,UV-emission Source 
Remove "PI Vir A" {ParentBody "PI Vir"}
Remove "PI Vir B" {ParentBody "PI Vir"}
Star "PI Vir A"
{
	DateUpdated     "2026-12-12"
	ParentBody      "HIP 58590"
	Class           "A5V"
	AbsMagn         -0.70
	MassSol         2.0
	RadSol          4.1
	LumBol          68
	Teff            8000
	Age             0.618

	BinaryOrbit     
	{
		PeriodDays      282.69
		Separation      0.393418896192734 // 3.55 mas
		Eccentricity    0.265
		Inclination     62.71
		AscendingNode   149.34
		Epoch           2448281.3906
		ArgOfPericenter 132
		MeanAnomaly     0
	}
}

Star "PI Vir B"
{
	ParentBody      "HIP 58590"
	Class           "B9.9?"
}

// Object * omi Vir  ---  Spectroscopic Binary  ---  OID=@1885389   (@@39167,0)  ---  coobox=13954 
// Object types: Spectroscopic Binary,Near-IR Source (λ < 3 µm),High Proper Motion Star,Chemically Peculiar Star,Star,Infra-Red Source,UV-emission Source 
Star "OMI Vir A"
{
	DateUpdated     "2026-12-12"
	ParentBody      "OMI Vir"
	Class           "G8IIICN0.5CH1Ba1"
	AbsMagn         0.52
	MassSol         2.7
	RadSol          11.2
	LumBol          57
	Teff            5107
	FeH             -0.30
	Age             0.88

	BinaryOrbit
	{
		Period          50.70
		SemiMajorAxis   21.1
		Eccentricity    0.12
		Inclination     147.8
		AscendingNode   34
		Epoch           2460663
		ArgOfPericenter 0
		MeanAnomaly     0
	}
}

Star "OMI Vir B"
{
	ParentBody      "OMI Vir"
	Class           "WD"
}