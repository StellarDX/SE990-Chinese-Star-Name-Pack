// Object * nu. Cen  ---  beta Cep Variable  ---  OID=@3421323   (@@46562,0)  ---  coobox=21765 
// Object types: beta Cep Variable,Near-IR Source (λ < 3 µm),Variable Star,Spectroscopic Binary,Star,Infra-Red Source,UV-emission Source 
Remove "NU Cen A" {ParentBody "NU Cen"}
Remove "NU Cen B" {ParentBody "NU Cen"}
Star "NU Cen A"
{
	DateUpdated     "2026-12-20"
	ParentBody      "HIP 67464"
	Class           "B2IV"
	AbsMagn         -2.4
	MassSol         7.1 // 10.2
	RadSol          3.93 // 4.56
	LumBol          3500 // 4700
	Teff            22400
	Age             0.0182

	BinaryOrbit     
	{
		PeriodDays      2.622
		Eccentricity    0
		Epoch           2450894.32
	}
}

Star "NU Cen B"
{
	ParentBody      "HIP 67464"
	Class           ""
	MassSol         0.59 // 1.45
	RadSol          1.30 // 2.1
	LumBol          1.91 // 5.25
	Teff            5790 // 6150
}

// Object * mu. Cen  ---  Be Star  ---  OID=@3421428   (@@62905,0)  ---  coobox=21764 
// Object types: Be Star,Emission-line Star,Double or Multiple Star,Near-IR Source (λ < 3 µm),Variable Star,Star,Infra-Red Source,UV-emission Source 
Star "MU Cen A"
{
	DateUpdated     "2026-12-20"
	ParentBody      "MU Cen"
	Class           "B2Vnpe"
	AbsMagn         -2.48
	MassSol         9.1
	DimensionsSol   (8.42, 6.8, 8.42)
	LumBol          2090
	Temperature     (17600, 23200, 17600)
	Teff            22410
	Age             0.0198
	RotationPeriod  11.615
}