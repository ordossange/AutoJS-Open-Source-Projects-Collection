.class public LvUK9P3/igXxg0/pqvuU0/sm/nZ1J30;
.super Ljava/lang/Object;


# static fields
.field public static final CK:[I

.field public static final FK:[I

.field public static final SM4_DECRYPT:I = 0x0

.field public static final SM4_ENCRYPT:I = 0x1

.field public static final SboxTable:[B


# direct methods
.method static constructor <clinit>()V
    .locals 23

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const/16 v0, 0x100

    new-array v0, v0, [B

    const/4 v1, 0x0

    const/16 v2, -0x2a

    aput-byte v2, v0, v1

    const/16 v1, -0x70

    const/4 v2, 0x1

    aput-byte v1, v0, v2

    const/16 v1, -0x17

    const/4 v3, 0x2

    aput-byte v1, v0, v3

    const/4 v1, -0x2

    const/4 v4, 0x3

    aput-byte v1, v0, v4

    const/16 v1, -0x34

    const/4 v5, 0x4

    aput-byte v1, v0, v5

    const/16 v1, -0x1f

    const/4 v6, 0x5

    aput-byte v1, v0, v6

    const/4 v1, 0x6

    const/16 v7, 0x3d

    aput-byte v7, v0, v1

    const/16 v8, -0x49

    const/4 v9, 0x7

    aput-byte v8, v0, v9

    const/16 v8, 0x8

    const/16 v10, 0x16

    aput-byte v10, v0, v8

    const/16 v11, -0x4a

    const/16 v12, 0x9

    aput-byte v11, v0, v12

    const/16 v11, 0xa

    const/16 v13, 0x14

    aput-byte v13, v0, v11

    const/16 v14, -0x3e

    const/16 v15, 0xb

    aput-byte v14, v0, v15

    const/16 v14, 0xc

    const/16 v16, 0x28

    aput-byte v16, v0, v14

    const/16 v17, -0x5

    const/16 v18, 0xd

    aput-byte v17, v0, v18

    const/16 v17, 0xe

    const/16 v19, 0x2c

    aput-byte v19, v0, v17

    const/16 v20, 0xf

    aput-byte v6, v0, v20

    const/16 v6, 0x2b

    const/16 v21, 0x10

    aput-byte v6, v0, v21

    const/16 v6, 0x11

    const/16 v22, 0x67

    aput-byte v22, v0, v6

    const/16 v6, 0x12

    const/16 v22, -0x66

    aput-byte v22, v0, v6

    const/16 v6, 0x13

    const/16 v22, 0x76

    aput-byte v22, v0, v6

    const/16 v6, 0x2a

    aput-byte v6, v0, v13

    const/16 v6, 0x15

    const/16 v13, -0x42

    aput-byte v13, v0, v6

    aput-byte v5, v0, v10

    const/16 v5, 0x17

    const/16 v6, -0x3d

    aput-byte v6, v0, v5

    const/16 v5, 0x18

    const/16 v6, -0x56

    aput-byte v6, v0, v5

    const/16 v5, 0x19

    const/16 v6, 0x44

    aput-byte v6, v0, v5

    const/16 v5, 0x1a

    const/16 v6, 0x13

    aput-byte v6, v0, v5

    const/16 v5, 0x1b

    const/16 v6, 0x26

    aput-byte v6, v0, v5

    const/16 v5, 0x1c

    const/16 v6, 0x49

    aput-byte v6, v0, v5

    const/16 v5, 0x1d

    const/16 v6, -0x7a

    aput-byte v6, v0, v5

    const/16 v5, 0x1e

    aput-byte v1, v0, v5

    const/16 v1, 0x1f

    const/16 v5, -0x67

    aput-byte v5, v0, v1

    const/16 v1, -0x64

    const/16 v5, 0x20

    aput-byte v1, v0, v5

    const/16 v1, 0x21

    const/16 v6, 0x42

    aput-byte v6, v0, v1

    const/16 v1, 0x22

    const/16 v6, 0x50

    aput-byte v6, v0, v1

    const/16 v1, 0x23

    const/16 v6, -0xc

    aput-byte v6, v0, v1

    const/16 v1, 0x24

    const/16 v6, -0x6f

    aput-byte v6, v0, v1

    const/16 v1, 0x25

    const/16 v6, -0x11

    aput-byte v6, v0, v1

    const/16 v1, 0x26

    const/16 v6, -0x68

    aput-byte v6, v0, v1

    const/16 v1, 0x27

    const/16 v6, 0x7a

    aput-byte v6, v0, v1

    const/16 v1, 0x33

    aput-byte v1, v0, v16

    const/16 v1, 0x29

    const/16 v6, 0x54

    aput-byte v6, v0, v1

    const/16 v1, 0x2a

    aput-byte v15, v0, v1

    const/16 v1, 0x2b

    const/16 v6, 0x43

    aput-byte v6, v0, v1

    const/16 v1, -0x13

    aput-byte v1, v0, v19

    const/16 v1, 0x2d

    const/16 v6, -0x31

    aput-byte v6, v0, v1

    const/16 v1, 0x2e

    const/16 v6, -0x54

    aput-byte v6, v0, v1

    const/16 v1, 0x2f

    const/16 v6, 0x62

    aput-byte v6, v0, v1

    const/16 v1, 0x30

    const/16 v6, -0x1c

    aput-byte v6, v0, v1

    const/16 v1, 0x31

    const/16 v6, -0x4d

    aput-byte v6, v0, v1

    const/16 v1, 0x32

    const/16 v6, 0x1c

    aput-byte v6, v0, v1

    const/16 v1, 0x33

    const/16 v6, -0x57

    aput-byte v6, v0, v1

    const/16 v1, 0x34

    const/16 v6, -0x37

    aput-byte v6, v0, v1

    const/16 v1, 0x35

    aput-byte v8, v0, v1

    const/16 v1, 0x36

    const/16 v6, -0x18

    aput-byte v6, v0, v1

    const/16 v1, 0x37

    const/16 v6, -0x6b

    aput-byte v6, v0, v1

    const/16 v1, 0x38

    const/16 v6, -0x80

    aput-byte v6, v0, v1

    const/16 v1, 0x39

    const/16 v6, -0x21

    aput-byte v6, v0, v1

    const/16 v1, 0x3a

    const/16 v6, -0x6c

    aput-byte v6, v0, v1

    const/16 v1, 0x3b

    const/4 v6, -0x6

    aput-byte v6, v0, v1

    const/16 v1, 0x3c

    const/16 v6, 0x75

    aput-byte v6, v0, v1

    const/16 v1, -0x71

    aput-byte v1, v0, v7

    const/16 v1, 0x3e

    const/16 v6, 0x3f

    aput-byte v6, v0, v1

    const/16 v1, 0x3f

    const/16 v6, -0x5a

    aput-byte v6, v0, v1

    const/16 v1, 0x40

    const/16 v6, 0x47

    aput-byte v6, v0, v1

    const/16 v1, 0x41

    aput-byte v9, v0, v1

    const/16 v1, 0x42

    const/16 v6, -0x59

    aput-byte v6, v0, v1

    const/16 v1, 0x43

    const/4 v6, -0x4

    aput-byte v6, v0, v1

    const/16 v1, 0x44

    const/16 v6, -0xd

    aput-byte v6, v0, v1

    const/16 v1, 0x45

    const/16 v6, 0x73

    aput-byte v6, v0, v1

    const/16 v1, 0x46

    const/16 v6, 0x17

    aput-byte v6, v0, v1

    const/16 v1, 0x47

    const/16 v6, -0x46

    aput-byte v6, v0, v1

    const/16 v1, 0x48

    const/16 v6, -0x7d

    aput-byte v6, v0, v1

    const/16 v1, 0x49

    const/16 v6, 0x59

    aput-byte v6, v0, v1

    const/16 v1, 0x4a

    const/16 v6, 0x3c

    aput-byte v6, v0, v1

    const/16 v1, 0x4b

    const/16 v6, 0x19

    aput-byte v6, v0, v1

    const/16 v1, 0x4c

    const/16 v6, -0x1a

    aput-byte v6, v0, v1

    const/16 v1, 0x4d

    const/16 v6, -0x7b

    aput-byte v6, v0, v1

    const/16 v1, 0x4e

    const/16 v6, 0x4f

    aput-byte v6, v0, v1

    const/16 v1, 0x4f

    const/16 v6, -0x58

    aput-byte v6, v0, v1

    const/16 v1, 0x50

    const/16 v6, 0x68

    aput-byte v6, v0, v1

    const/16 v1, 0x51

    const/16 v6, 0x6b

    aput-byte v6, v0, v1

    const/16 v1, 0x52

    const/16 v6, -0x7f

    aput-byte v6, v0, v1

    const/16 v1, 0x53

    const/16 v6, -0x4e

    aput-byte v6, v0, v1

    const/16 v1, 0x54

    const/16 v6, 0x71

    aput-byte v6, v0, v1

    const/16 v1, 0x55

    const/16 v6, 0x64

    aput-byte v6, v0, v1

    const/16 v1, 0x56

    const/16 v6, -0x26

    aput-byte v6, v0, v1

    const/16 v1, 0x57

    const/16 v6, -0x75

    aput-byte v6, v0, v1

    const/16 v1, 0x58

    const/4 v6, -0x8

    aput-byte v6, v0, v1

    const/16 v1, 0x59

    const/16 v6, -0x15

    aput-byte v6, v0, v1

    const/16 v1, 0x5a

    aput-byte v20, v0, v1

    const/16 v1, 0x5b

    const/16 v6, 0x4b

    aput-byte v6, v0, v1

    const/16 v1, 0x5c

    const/16 v6, 0x70

    aput-byte v6, v0, v1

    const/16 v1, 0x5d

    const/16 v6, 0x56

    aput-byte v6, v0, v1

    const/16 v1, 0x5e

    const/16 v6, -0x63

    aput-byte v6, v0, v1

    const/16 v1, 0x5f

    const/16 v6, 0x35

    aput-byte v6, v0, v1

    const/16 v1, 0x60

    const/16 v6, 0x1e

    aput-byte v6, v0, v1

    const/16 v1, 0x61

    const/16 v6, 0x24

    aput-byte v6, v0, v1

    const/16 v1, 0x62

    aput-byte v17, v0, v1

    const/16 v1, 0x63

    const/16 v6, 0x5e

    aput-byte v6, v0, v1

    const/16 v1, 0x64

    const/16 v6, 0x63

    aput-byte v6, v0, v1

    const/16 v1, 0x65

    const/16 v6, 0x58

    aput-byte v6, v0, v1

    const/16 v1, 0x66

    const/16 v6, -0x2f

    aput-byte v6, v0, v1

    const/16 v1, 0x67

    const/16 v6, -0x5e

    aput-byte v6, v0, v1

    const/16 v1, 0x68

    const/16 v6, 0x25

    aput-byte v6, v0, v1

    const/16 v1, 0x69

    const/16 v6, 0x22

    aput-byte v6, v0, v1

    const/16 v1, 0x6a

    const/16 v6, 0x7c

    aput-byte v6, v0, v1

    const/16 v1, 0x6b

    const/16 v6, 0x3b

    aput-byte v6, v0, v1

    const/16 v1, 0x6c

    aput-byte v2, v0, v1

    const/16 v1, 0x6d

    const/16 v2, 0x21

    aput-byte v2, v0, v1

    const/16 v1, 0x6e

    const/16 v2, 0x78

    aput-byte v2, v0, v1

    const/16 v1, 0x6f

    const/16 v2, -0x79

    aput-byte v2, v0, v1

    const/16 v1, 0x70

    const/16 v2, -0x2c

    aput-byte v2, v0, v1

    const/16 v1, 0x72

    const/16 v2, 0x46

    aput-byte v2, v0, v1

    const/16 v1, 0x73

    const/16 v2, 0x57

    aput-byte v2, v0, v1

    const/16 v1, 0x74

    const/16 v2, -0x61

    aput-byte v2, v0, v1

    const/16 v1, 0x75

    const/16 v2, -0x2d

    aput-byte v2, v0, v1

    const/16 v1, 0x76

    const/16 v2, 0x27

    aput-byte v2, v0, v1

    const/16 v1, 0x77

    const/16 v2, 0x52

    aput-byte v2, v0, v1

    const/16 v1, 0x78

    const/16 v2, 0x4c

    aput-byte v2, v0, v1

    const/16 v1, 0x79

    const/16 v2, 0x36

    aput-byte v2, v0, v1

    const/16 v1, 0x7a

    aput-byte v3, v0, v1

    const/16 v1, 0x7b

    const/16 v2, -0x19

    aput-byte v2, v0, v1

    const/16 v1, 0x7c

    const/16 v2, -0x60

    aput-byte v2, v0, v1

    const/16 v1, 0x7d

    const/16 v2, -0x3c

    aput-byte v2, v0, v1

    const/16 v1, 0x7e

    const/16 v2, -0x38

    aput-byte v2, v0, v1

    const/16 v1, 0x7f

    const/16 v2, -0x62

    aput-byte v2, v0, v1

    const/16 v1, 0x80

    const/16 v2, -0x16

    aput-byte v2, v0, v1

    const/16 v1, 0x81

    const/16 v2, -0x41

    aput-byte v2, v0, v1

    const/16 v1, 0x82

    const/16 v2, -0x76

    aput-byte v2, v0, v1

    const/16 v1, 0x83

    const/16 v2, -0x2e

    aput-byte v2, v0, v1

    const/16 v1, 0x84

    const/16 v2, 0x40

    aput-byte v2, v0, v1

    const/16 v1, 0x85

    const/16 v2, -0x39

    aput-byte v2, v0, v1

    const/16 v1, 0x86

    const/16 v2, 0x38

    aput-byte v2, v0, v1

    const/16 v1, 0x87

    const/16 v2, -0x4b

    aput-byte v2, v0, v1

    const/16 v1, 0x88

    const/16 v2, -0x5d

    aput-byte v2, v0, v1

    const/16 v1, 0x89

    const/16 v2, -0x9

    aput-byte v2, v0, v1

    const/16 v1, 0x8a

    const/16 v2, -0xe

    aput-byte v2, v0, v1

    const/16 v1, 0x8b

    const/16 v2, -0x32

    aput-byte v2, v0, v1

    const/16 v1, 0x8c

    const/4 v2, -0x7

    aput-byte v2, v0, v1

    const/16 v1, 0x8d

    const/16 v2, 0x61

    aput-byte v2, v0, v1

    const/16 v1, 0x8e

    const/16 v2, 0x15

    aput-byte v2, v0, v1

    const/16 v1, 0x8f

    const/16 v2, -0x5f

    aput-byte v2, v0, v1

    const/16 v1, 0x90

    const/16 v2, -0x20

    aput-byte v2, v0, v1

    const/16 v1, 0x91

    const/16 v2, -0x52

    aput-byte v2, v0, v1

    const/16 v1, 0x92

    const/16 v2, 0x5d

    aput-byte v2, v0, v1

    const/16 v1, 0x93

    const/16 v2, -0x5c

    aput-byte v2, v0, v1

    const/16 v1, 0x94

    const/16 v2, -0x65

    aput-byte v2, v0, v1

    const/16 v1, 0x95

    const/16 v2, 0x34

    aput-byte v2, v0, v1

    const/16 v1, 0x96

    const/16 v2, 0x1a

    aput-byte v2, v0, v1

    const/16 v1, 0x97

    const/16 v2, 0x55

    aput-byte v2, v0, v1

    const/16 v1, 0x98

    const/16 v2, -0x53

    aput-byte v2, v0, v1

    const/16 v1, 0x99

    const/16 v2, -0x6d

    aput-byte v2, v0, v1

    const/16 v1, 0x9a

    const/16 v2, 0x32

    aput-byte v2, v0, v1

    const/16 v1, 0x9b

    const/16 v2, 0x30

    aput-byte v2, v0, v1

    const/16 v1, 0x9c

    const/16 v2, -0xb

    aput-byte v2, v0, v1

    const/16 v1, 0x9d

    const/16 v2, -0x74

    aput-byte v2, v0, v1

    const/16 v1, 0x9e

    const/16 v2, -0x4f

    aput-byte v2, v0, v1

    const/16 v1, 0x9f

    const/16 v2, -0x1d

    aput-byte v2, v0, v1

    const/16 v1, 0xa0

    const/16 v2, 0x1d

    aput-byte v2, v0, v1

    const/16 v1, 0xa1

    const/16 v2, -0xa

    aput-byte v2, v0, v1

    const/16 v1, 0xa2

    const/16 v2, -0x1e

    aput-byte v2, v0, v1

    const/16 v1, 0xa3

    const/16 v2, 0x2e

    aput-byte v2, v0, v1

    const/16 v1, 0xa4

    const/16 v2, -0x7e

    aput-byte v2, v0, v1

    const/16 v1, 0xa5

    const/16 v2, 0x66

    aput-byte v2, v0, v1

    const/16 v1, 0xa6

    const/16 v2, -0x36

    aput-byte v2, v0, v1

    const/16 v1, 0xa7

    const/16 v2, 0x60

    aput-byte v2, v0, v1

    const/16 v1, 0xa8

    const/16 v2, -0x40

    aput-byte v2, v0, v1

    const/16 v1, 0xa9

    const/16 v2, 0x29

    aput-byte v2, v0, v1

    const/16 v1, 0xaa

    const/16 v2, 0x23

    aput-byte v2, v0, v1

    const/16 v1, 0xab

    const/16 v2, -0x55

    aput-byte v2, v0, v1

    const/16 v1, 0xac

    aput-byte v18, v0, v1

    const/16 v1, 0xad

    const/16 v2, 0x53

    aput-byte v2, v0, v1

    const/16 v1, 0xae

    const/16 v2, 0x4e

    aput-byte v2, v0, v1

    const/16 v1, 0xaf

    const/16 v2, 0x6f

    aput-byte v2, v0, v1

    const/16 v1, 0xb0

    const/16 v2, -0x2b

    aput-byte v2, v0, v1

    const/16 v1, 0xb1

    const/16 v2, -0x25

    aput-byte v2, v0, v1

    const/16 v1, 0xb2

    const/16 v2, 0x37

    aput-byte v2, v0, v1

    const/16 v1, 0xb3

    const/16 v2, 0x45

    aput-byte v2, v0, v1

    const/16 v1, 0xb4

    const/16 v2, -0x22

    aput-byte v2, v0, v1

    const/16 v1, 0xb5

    const/4 v2, -0x3

    aput-byte v2, v0, v1

    const/16 v1, 0xb6

    const/16 v2, -0x72

    aput-byte v2, v0, v1

    const/16 v1, 0xb7

    const/16 v2, 0x2f

    aput-byte v2, v0, v1

    const/16 v1, 0xb8

    aput-byte v4, v0, v1

    const/16 v1, 0xb9

    const/4 v2, -0x1

    aput-byte v2, v0, v1

    const/16 v1, 0xba

    const/16 v2, 0x6a

    aput-byte v2, v0, v1

    const/16 v1, 0xbb

    const/16 v2, 0x72

    aput-byte v2, v0, v1

    const/16 v1, 0xbc

    const/16 v2, 0x6d

    aput-byte v2, v0, v1

    const/16 v1, 0xbd

    const/16 v2, 0x6c

    aput-byte v2, v0, v1

    const/16 v1, 0xbe

    const/16 v2, 0x5b

    aput-byte v2, v0, v1

    const/16 v1, 0xbf

    const/16 v2, 0x51

    aput-byte v2, v0, v1

    const/16 v1, 0xc0

    const/16 v2, -0x73

    aput-byte v2, v0, v1

    const/16 v1, 0xc1

    const/16 v2, 0x1b

    aput-byte v2, v0, v1

    const/16 v1, 0xc2

    const/16 v2, -0x51

    aput-byte v2, v0, v1

    const/16 v1, 0xc3

    const/16 v2, -0x6e

    aput-byte v2, v0, v1

    const/16 v1, 0xc4

    const/16 v2, -0x45

    aput-byte v2, v0, v1

    const/16 v1, 0xc5

    const/16 v2, -0x23

    aput-byte v2, v0, v1

    const/16 v1, 0xc6

    const/16 v2, -0x44

    aput-byte v2, v0, v1

    const/16 v1, 0xc7

    const/16 v2, 0x7f

    aput-byte v2, v0, v1

    const/16 v1, 0xc8

    const/16 v2, 0x11

    aput-byte v2, v0, v1

    const/16 v1, 0xc9

    const/16 v2, -0x27

    aput-byte v2, v0, v1

    const/16 v1, 0xca

    const/16 v2, 0x5c

    aput-byte v2, v0, v1

    const/16 v1, 0xcb

    const/16 v2, 0x41

    aput-byte v2, v0, v1

    const/16 v1, 0xcc

    const/16 v2, 0x1f

    aput-byte v2, v0, v1

    const/16 v1, 0xcd

    aput-byte v21, v0, v1

    const/16 v1, 0xce

    const/16 v2, 0x5a

    aput-byte v2, v0, v1

    const/16 v1, 0xcf

    const/16 v2, -0x28

    aput-byte v2, v0, v1

    const/16 v1, 0xd0

    aput-byte v11, v0, v1

    const/16 v1, 0xd1

    const/16 v2, -0x3f

    aput-byte v2, v0, v1

    const/16 v1, 0xd2

    const/16 v2, 0x31

    aput-byte v2, v0, v1

    const/16 v1, 0xd3

    const/16 v2, -0x78

    aput-byte v2, v0, v1

    const/16 v1, 0xd4

    const/16 v2, -0x5b

    aput-byte v2, v0, v1

    const/16 v1, 0xd5

    const/16 v2, -0x33

    aput-byte v2, v0, v1

    const/16 v1, 0xd6

    const/16 v2, 0x7b

    aput-byte v2, v0, v1

    const/16 v1, 0xd7

    const/16 v2, -0x43

    aput-byte v2, v0, v1

    const/16 v1, 0xd8

    const/16 v2, 0x2d

    aput-byte v2, v0, v1

    const/16 v1, 0xd9

    const/16 v2, 0x74

    aput-byte v2, v0, v1

    const/16 v1, 0xda

    const/16 v2, -0x30

    aput-byte v2, v0, v1

    const/16 v1, 0xdb

    const/16 v2, 0x12

    aput-byte v2, v0, v1

    const/16 v1, 0xdc

    const/16 v2, -0x48

    aput-byte v2, v0, v1

    const/16 v1, 0xdd

    const/16 v2, -0x1b

    aput-byte v2, v0, v1

    const/16 v1, 0xde

    const/16 v2, -0x4c

    aput-byte v2, v0, v1

    const/16 v1, 0xdf

    const/16 v2, -0x50

    aput-byte v2, v0, v1

    const/16 v1, 0xe0

    const/16 v2, -0x77

    aput-byte v2, v0, v1

    const/16 v1, 0xe1

    const/16 v2, 0x69

    aput-byte v2, v0, v1

    const/16 v1, 0xe2

    const/16 v2, -0x69

    aput-byte v2, v0, v1

    const/16 v1, 0xe3

    const/16 v2, 0x4a

    aput-byte v2, v0, v1

    const/16 v1, 0xe4

    aput-byte v14, v0, v1

    const/16 v1, 0xe5

    const/16 v2, -0x6a

    aput-byte v2, v0, v1

    const/16 v1, 0xe6

    const/16 v2, 0x77

    aput-byte v2, v0, v1

    const/16 v1, 0xe7

    const/16 v2, 0x7e

    aput-byte v2, v0, v1

    const/16 v1, 0xe8

    const/16 v2, 0x65

    aput-byte v2, v0, v1

    const/16 v1, 0xe9

    const/16 v2, -0x47

    aput-byte v2, v0, v1

    const/16 v1, 0xea

    const/16 v2, -0xf

    aput-byte v2, v0, v1

    const/16 v1, 0xeb

    aput-byte v12, v0, v1

    const/16 v1, 0xec

    const/16 v2, -0x3b

    aput-byte v2, v0, v1

    const/16 v1, 0xed

    const/16 v2, 0x6e

    aput-byte v2, v0, v1

    const/16 v1, 0xee

    const/16 v2, -0x3a

    aput-byte v2, v0, v1

    const/16 v1, 0xef

    const/16 v2, -0x7c

    aput-byte v2, v0, v1

    const/16 v1, 0xf0

    const/16 v2, 0x18

    aput-byte v2, v0, v1

    const/16 v1, 0xf1

    const/16 v2, -0x10

    aput-byte v2, v0, v1

    const/16 v1, 0xf2

    const/16 v2, 0x7d

    aput-byte v2, v0, v1

    const/16 v1, 0xf3

    const/16 v2, -0x14

    aput-byte v2, v0, v1

    const/16 v1, 0xf4

    const/16 v2, 0x3a

    aput-byte v2, v0, v1

    const/16 v1, 0xf5

    const/16 v2, -0x24

    aput-byte v2, v0, v1

    const/16 v1, 0xf6

    const/16 v2, 0x4d

    aput-byte v2, v0, v1

    const/16 v1, 0xf7

    aput-byte v5, v0, v1

    const/16 v1, 0xf8

    const/16 v2, 0x79

    aput-byte v2, v0, v1

    const/16 v1, 0xf9

    const/16 v2, -0x12

    aput-byte v2, v0, v1

    const/16 v1, 0xfa

    const/16 v2, 0x5f

    aput-byte v2, v0, v1

    const/16 v1, 0xfb

    const/16 v2, 0x3e

    aput-byte v2, v0, v1

    const/16 v1, 0xfc

    const/16 v2, -0x29

    aput-byte v2, v0, v1

    const/16 v1, 0xfd

    const/16 v2, -0x35

    aput-byte v2, v0, v1

    const/16 v1, 0xfe

    const/16 v2, 0x39

    aput-byte v2, v0, v1

    const/16 v1, 0xff

    const/16 v2, 0x48

    aput-byte v2, v0, v1

    sput-object v0, LvUK9P3/igXxg0/pqvuU0/sm/nZ1J30;->SboxTable:[B

    const v0, 0x677d9197

    const v1, -0x4d8fdd24

    const v2, -0x5c4e453a

    const v3, 0x56aa3350

    filled-new-array {v2, v3, v0, v1}, [I

    move-result-object v0

    sput-object v0, LvUK9P3/igXxg0/pqvuU0/sm/nZ1J30;->FK:[I

    new-array v0, v5, [I

    fill-array-data v0, :array_0

    sput-object v0, LvUK9P3/igXxg0/pqvuU0/sm/nZ1J30;->CK:[I

    return-void

    :array_0
    .array-data 4
        0x70e15
        0x1c232a31
        0x383f464d
        0x545b6269
        0x70777e85    # 3.06383E29f
        -0x736c655f    # -2.2742E-31f
        -0x57504943
        -0x3b342d27
        -0x1f18110b
        -0x3fcf5ef
        0x181f262d
        0x343b4249
        0x50575e65
        0x6c737a81
        -0x77706963
        -0x5b544d47
        -0x3f38312b
        -0x231c150f
        -0x700f9f3
        0x141b2229
        0x30373e45
        0x4c535a61    # 5.5404932E7f
        0x686f767d
        -0x7b746d67
        -0x5f58514b
        -0x433c352f
        -0x27201913
        -0xb04fdf7
        0x10171e25
        0x2c333a41
        0x484f565d
        0x646b7279
    .end array-data
.end method

.method public constructor <init>()V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method private cHsDc3(J)J
    .locals 7

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const/4 v0, 0x4

    new-array v1, v0, [B

    const/4 v2, 0x0

    invoke-direct {p0, p1, p2, v1, v2}, LvUK9P3/igXxg0/pqvuU0/sm/nZ1J30;->htT469(J[BI)V

    aget-byte p1, v1, v2

    invoke-direct {p0, p1}, LvUK9P3/igXxg0/pqvuU0/sm/nZ1J30;->sUmJu0(B)B

    move-result p1

    const/4 p2, 0x1

    aget-byte v3, v1, p2

    invoke-direct {p0, v3}, LvUK9P3/igXxg0/pqvuU0/sm/nZ1J30;->sUmJu0(B)B

    move-result v3

    const/4 v4, 0x2

    aget-byte v5, v1, v4

    invoke-direct {p0, v5}, LvUK9P3/igXxg0/pqvuU0/sm/nZ1J30;->sUmJu0(B)B

    move-result v5

    const/4 v6, 0x3

    aget-byte v1, v1, v6

    invoke-direct {p0, v1}, LvUK9P3/igXxg0/pqvuU0/sm/nZ1J30;->sUmJu0(B)B

    move-result v1

    new-array v0, v0, [B

    aput-byte p1, v0, v2

    aput-byte v3, v0, p2

    aput-byte v5, v0, v4

    aput-byte v1, v0, v6

    invoke-direct {p0, v0, v2}, LvUK9P3/igXxg0/pqvuU0/sm/nZ1J30;->kCx150([BI)J

    move-result-wide p1

    const/16 v0, 0xd

    invoke-direct {p0, p1, p2, v0}, LvUK9P3/igXxg0/pqvuU0/sm/nZ1J30;->noi9e3(JI)J

    move-result-wide v0

    xor-long/2addr v0, p1

    const/16 v2, 0x17

    invoke-direct {p0, p1, p2, v2}, LvUK9P3/igXxg0/pqvuU0/sm/nZ1J30;->noi9e3(JI)J

    move-result-wide p1

    xor-long/2addr p1, v0

    return-wide p1
.end method

.method private g3MXt4(JI)J
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    shl-long/2addr p1, p3

    return-wide p1
.end method

.method private h8hDD0([BI)[B
    .locals 4

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const/4 v0, 0x0

    if-nez p1, :cond_1

    return-object v0

    :cond_1
    check-cast v0, [B

    const/4 v0, 0x1

    const/4 v1, 0x0

    if-ne p2, v0, :cond_3

    array-length p2, p1

    rem-int/lit8 p2, p2, 0x10

    rsub-int/lit8 p2, p2, 0x10

    array-length v0, p1

    add-int/2addr v0, p2

    new-array v2, v0, [B

    array-length v0, p1

    invoke-static {p1, v1, v2, v1, v0}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    :goto_1
    if-lt v1, p2, :cond_2

    goto :goto_2

    :cond_2
    array-length v0, p1

    add-int/2addr v0, v1

    int-to-byte v3, p2

    aput-byte v3, v2, v0

    add-int/lit8 v1, v1, 0x1

    goto :goto_1

    :cond_3
    array-length p2, p1

    sub-int/2addr p2, v0

    aget-byte p2, p1, p2

    array-length v0, p1

    sub-int/2addr v0, p2

    new-array v2, v0, [B

    array-length v0, p1

    sub-int/2addr v0, p2

    invoke-static {p1, v1, v2, v1, v0}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    :goto_2
    return-object v2
.end method

.method private hiQL01([J[B[B)V
    .locals 22

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    move-object/from16 v11, p0

    move-object/from16 v0, p2

    move-object/from16 v12, p3

    const/16 v1, 0x24

    new-array v13, v1, [J

    const/4 v14, 0x0

    invoke-direct {v11, v0, v14}, LvUK9P3/igXxg0/pqvuU0/sm/nZ1J30;->kCx150([BI)J

    move-result-wide v1

    aput-wide v1, v13, v14

    const/4 v15, 0x4

    invoke-direct {v11, v0, v15}, LvUK9P3/igXxg0/pqvuU0/sm/nZ1J30;->kCx150([BI)J

    move-result-wide v1

    const/4 v3, 0x1

    aput-wide v1, v13, v3

    const/16 v9, 0x8

    invoke-direct {v11, v0, v9}, LvUK9P3/igXxg0/pqvuU0/sm/nZ1J30;->kCx150([BI)J

    move-result-wide v1

    const/4 v3, 0x2

    aput-wide v1, v13, v3

    const/16 v10, 0xc

    invoke-direct {v11, v0, v10}, LvUK9P3/igXxg0/pqvuU0/sm/nZ1J30;->kCx150([BI)J

    move-result-wide v0

    const/4 v2, 0x3

    aput-wide v0, v13, v2

    move v0, v14

    :goto_1
    const/16 v1, 0x20

    if-lt v0, v1, :cond_1

    const/16 v0, 0x23

    aget-wide v2, v13, v0

    invoke-direct {v11, v2, v3, v12, v14}, LvUK9P3/igXxg0/pqvuU0/sm/nZ1J30;->htT469(J[BI)V

    const/16 v0, 0x22

    aget-wide v2, v13, v0

    invoke-direct {v11, v2, v3, v12, v15}, LvUK9P3/igXxg0/pqvuU0/sm/nZ1J30;->htT469(J[BI)V

    const/16 v0, 0x21

    aget-wide v2, v13, v0

    invoke-direct {v11, v2, v3, v12, v9}, LvUK9P3/igXxg0/pqvuU0/sm/nZ1J30;->htT469(J[BI)V

    aget-wide v0, v13, v1

    invoke-direct {v11, v0, v1, v12, v10}, LvUK9P3/igXxg0/pqvuU0/sm/nZ1J30;->htT469(J[BI)V

    return-void

    :cond_1
    add-int/lit8 v16, v0, 0x4

    aget-wide v1, v13, v0

    add-int/lit8 v17, v0, 0x1

    aget-wide v3, v13, v17

    add-int/lit8 v5, v0, 0x2

    aget-wide v5, v13, v5

    add-int/lit8 v7, v0, 0x3

    aget-wide v7, v13, v7

    aget-wide v18, p1, v0

    move-object/from16 v0, p0

    move/from16 v20, v9

    move/from16 v21, v10

    move-wide/from16 v9, v18

    invoke-direct/range {v0 .. v10}, LvUK9P3/igXxg0/pqvuU0/sm/nZ1J30;->zt8HW1(JJJJJ)J

    move-result-wide v0

    aput-wide v0, v13, v16

    move/from16 v0, v17

    move/from16 v9, v20

    move/from16 v10, v21

    goto :goto_1
.end method

.method private htT469(J[BI)V
    .locals 6

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const/16 v0, 0x18

    shr-long v0, p1, v0

    const-wide/16 v2, 0xff

    and-long/2addr v0, v2

    long-to-int v0, v0

    int-to-byte v0, v0

    aput-byte v0, p3, p4

    add-int/lit8 v0, p4, 0x1

    const/16 v1, 0x10

    shr-long v4, p1, v1

    and-long/2addr v4, v2

    long-to-int v1, v4

    int-to-byte v1, v1

    aput-byte v1, p3, v0

    add-int/lit8 v0, p4, 0x2

    const/16 v1, 0x8

    shr-long v4, p1, v1

    and-long/2addr v4, v2

    long-to-int v1, v4

    int-to-byte v1, v1

    aput-byte v1, p3, v0

    add-int/lit8 p4, p4, 0x3

    and-long/2addr p1, v2

    long-to-int p1, p1

    int-to-byte p1, p1

    aput-byte p1, p3, p4

    return-void
.end method

.method private kCx150([BI)J
    .locals 4

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    aget-byte v0, p1, p2

    and-int/lit16 v0, v0, 0xff

    int-to-long v0, v0

    const/16 v2, 0x18

    shl-long/2addr v0, v2

    add-int/lit8 v2, p2, 0x1

    aget-byte v2, p1, v2

    and-int/lit16 v2, v2, 0xff

    shl-int/lit8 v2, v2, 0x10

    int-to-long v2, v2

    or-long/2addr v0, v2

    add-int/lit8 v2, p2, 0x2

    aget-byte v2, p1, v2

    and-int/lit16 v2, v2, 0xff

    shl-int/lit8 v2, v2, 0x8

    int-to-long v2, v2

    or-long/2addr v0, v2

    add-int/lit8 p2, p2, 0x3

    aget-byte p1, p1, p2

    and-int/lit16 p1, p1, 0xff

    int-to-long p1, p1

    const-wide v2, 0xffffffffL

    and-long/2addr p1, v2

    or-long/2addr p1, v0

    return-wide p1
.end method

.method private lBrcu4([JI)V
    .locals 5

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    aget-wide v0, p1, p2

    rsub-int/lit8 v2, p2, 0x1f

    aget-wide v3, p1, v2

    aput-wide v3, p1, p2

    aput-wide v0, p1, v2

    return-void
.end method

.method private nX4WA9([J[B)V
    .locals 11

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const/16 v0, 0x24

    new-array v0, v0, [J

    const/4 v1, 0x0

    invoke-direct {p0, p2, v1}, LvUK9P3/igXxg0/pqvuU0/sm/nZ1J30;->kCx150([BI)J

    move-result-wide v2

    const/4 v4, 0x4

    invoke-direct {p0, p2, v4}, LvUK9P3/igXxg0/pqvuU0/sm/nZ1J30;->kCx150([BI)J

    move-result-wide v5

    const/16 v7, 0x8

    invoke-direct {p0, p2, v7}, LvUK9P3/igXxg0/pqvuU0/sm/nZ1J30;->kCx150([BI)J

    move-result-wide v7

    const/16 v9, 0xc

    invoke-direct {p0, p2, v9}, LvUK9P3/igXxg0/pqvuU0/sm/nZ1J30;->kCx150([BI)J

    move-result-wide v9

    new-array p2, v4, [J

    aput-wide v2, p2, v1

    const/4 v2, 0x1

    aput-wide v5, p2, v2

    const/4 v3, 0x2

    aput-wide v7, p2, v3

    const/4 v4, 0x3

    aput-wide v9, p2, v4

    aget-wide v5, p2, v1

    sget-object v7, LvUK9P3/igXxg0/pqvuU0/sm/nZ1J30;->FK:[I

    aget v8, v7, v1

    int-to-long v8, v8

    xor-long/2addr v5, v8

    aput-wide v5, v0, v1

    aget-wide v5, p2, v2

    aget v8, v7, v2

    int-to-long v8, v8

    xor-long/2addr v5, v8

    aput-wide v5, v0, v2

    aget-wide v5, p2, v3

    aget v2, v7, v3

    int-to-long v8, v2

    xor-long/2addr v5, v8

    aput-wide v5, v0, v3

    aget-wide v2, p2, v4

    aget p2, v7, v4

    int-to-long v5, p2

    xor-long/2addr v2, v5

    aput-wide v2, v0, v4

    :goto_1
    const/16 p2, 0x20

    if-lt v1, p2, :cond_1

    return-void

    :cond_1
    add-int/lit8 p2, v1, 0x4

    aget-wide v2, v0, v1

    add-int/lit8 v4, v1, 0x1

    aget-wide v5, v0, v4

    add-int/lit8 v7, v1, 0x2

    aget-wide v7, v0, v7

    xor-long/2addr v5, v7

    add-int/lit8 v7, v1, 0x3

    aget-wide v7, v0, v7

    xor-long/2addr v5, v7

    sget-object v7, LvUK9P3/igXxg0/pqvuU0/sm/nZ1J30;->CK:[I

    aget v7, v7, v1

    int-to-long v7, v7

    xor-long/2addr v5, v7

    invoke-direct {p0, v5, v6}, LvUK9P3/igXxg0/pqvuU0/sm/nZ1J30;->cHsDc3(J)J

    move-result-wide v5

    xor-long/2addr v2, v5

    aput-wide v2, v0, p2

    aput-wide v2, p1, v1

    move v1, v4

    goto :goto_1
.end method

.method private noi9e3(JI)J
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-direct {p0, p1, p2, p3}, LvUK9P3/igXxg0/pqvuU0/sm/nZ1J30;->g3MXt4(JI)J

    move-result-wide v0

    rsub-int/lit8 p3, p3, 0x20

    shr-long/2addr p1, p3

    or-long/2addr p1, v0

    return-wide p1
.end method

.method private sUmJu0(B)B
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    and-int/lit16 p1, p1, 0xff

    sget-object v0, LvUK9P3/igXxg0/pqvuU0/sm/nZ1J30;->SboxTable:[B

    aget-byte p1, v0, p1

    return p1
.end method

.method private zFxIM7(J)J
    .locals 7

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const/4 v0, 0x4

    new-array v1, v0, [B

    const/4 v2, 0x0

    invoke-direct {p0, p1, p2, v1, v2}, LvUK9P3/igXxg0/pqvuU0/sm/nZ1J30;->htT469(J[BI)V

    aget-byte p1, v1, v2

    invoke-direct {p0, p1}, LvUK9P3/igXxg0/pqvuU0/sm/nZ1J30;->sUmJu0(B)B

    move-result p1

    const/4 p2, 0x1

    aget-byte v3, v1, p2

    invoke-direct {p0, v3}, LvUK9P3/igXxg0/pqvuU0/sm/nZ1J30;->sUmJu0(B)B

    move-result v3

    const/4 v4, 0x2

    aget-byte v5, v1, v4

    invoke-direct {p0, v5}, LvUK9P3/igXxg0/pqvuU0/sm/nZ1J30;->sUmJu0(B)B

    move-result v5

    const/4 v6, 0x3

    aget-byte v1, v1, v6

    invoke-direct {p0, v1}, LvUK9P3/igXxg0/pqvuU0/sm/nZ1J30;->sUmJu0(B)B

    move-result v1

    new-array v0, v0, [B

    aput-byte p1, v0, v2

    aput-byte v3, v0, p2

    aput-byte v5, v0, v4

    aput-byte v1, v0, v6

    invoke-direct {p0, v0, v2}, LvUK9P3/igXxg0/pqvuU0/sm/nZ1J30;->kCx150([BI)J

    move-result-wide p1

    invoke-direct {p0, p1, p2, v4}, LvUK9P3/igXxg0/pqvuU0/sm/nZ1J30;->noi9e3(JI)J

    move-result-wide v0

    xor-long/2addr v0, p1

    const/16 v2, 0xa

    invoke-direct {p0, p1, p2, v2}, LvUK9P3/igXxg0/pqvuU0/sm/nZ1J30;->noi9e3(JI)J

    move-result-wide v2

    xor-long/2addr v0, v2

    const/16 v2, 0x12

    invoke-direct {p0, p1, p2, v2}, LvUK9P3/igXxg0/pqvuU0/sm/nZ1J30;->noi9e3(JI)J

    move-result-wide v2

    xor-long/2addr v0, v2

    const/16 v2, 0x18

    invoke-direct {p0, p1, p2, v2}, LvUK9P3/igXxg0/pqvuU0/sm/nZ1J30;->noi9e3(JI)J

    move-result-wide p1

    xor-long/2addr p1, v0

    return-wide p1
.end method

.method private zt8HW1(JJJJJ)J
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    xor-long/2addr p3, p5

    xor-long/2addr p3, p7

    xor-long/2addr p3, p9

    invoke-direct {p0, p3, p4}, LvUK9P3/igXxg0/pqvuU0/sm/nZ1J30;->zFxIM7(J)J

    move-result-wide p3

    xor-long/2addr p1, p3

    return-wide p1
.end method


# virtual methods
.method public sm4_crypt_cbc(LvUK9P3/igXxg0/pqvuU0/sm/saDho4;[B[B)[B
    .locals 10
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    if-eqz p2, :cond_9

    array-length v0, p2

    const/16 v1, 0x10

    if-ne v0, v1, :cond_9

    if-eqz p3, :cond_8

    iget-boolean v0, p1, LvUK9P3/igXxg0/pqvuU0/sm/saDho4;->isPadding:Z

    const/4 v2, 0x1

    if-eqz v0, :cond_1

    iget v0, p1, LvUK9P3/igXxg0/pqvuU0/sm/saDho4;->mode:I

    if-ne v0, v2, :cond_1

    invoke-direct {p0, p3, v2}, LvUK9P3/igXxg0/pqvuU0/sm/nZ1J30;->h8hDD0([BI)[B

    move-result-object p3

    :cond_1
    array-length v0, p3

    new-instance v3, Ljava/io/ByteArrayInputStream;

    invoke-direct {v3, p3}, Ljava/io/ByteArrayInputStream;-><init>([B)V

    new-instance p3, Ljava/io/ByteArrayOutputStream;

    invoke-direct {p3}, Ljava/io/ByteArrayOutputStream;-><init>()V

    iget v4, p1, LvUK9P3/igXxg0/pqvuU0/sm/saDho4;->mode:I

    const/4 v5, 0x0

    if-ne v4, v2, :cond_4

    move v2, v0

    :goto_1
    if-gtz v2, :cond_2

    goto :goto_4

    :cond_2
    new-array v4, v1, [B

    new-array v6, v1, [B

    new-array v7, v1, [B

    invoke-virtual {v3, v4}, Ljava/io/ByteArrayInputStream;->read([B)I

    move v0, v5

    :goto_2
    if-lt v0, v1, :cond_3

    iget-object v0, p1, LvUK9P3/igXxg0/pqvuU0/sm/saDho4;->sk:[J

    invoke-direct {p0, v0, v6, v7}, LvUK9P3/igXxg0/pqvuU0/sm/nZ1J30;->hiQL01([J[B[B)V

    invoke-static {v7, v5, p2, v5, v1}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    invoke-virtual {p3, v7}, Ljava/io/ByteArrayOutputStream;->write([B)V

    add-int/lit8 v2, v2, -0x10

    goto :goto_1

    :cond_3
    aget-byte v8, v4, v0

    aget-byte v9, p2, v0

    xor-int/2addr v8, v9

    int-to-byte v8, v8

    aput-byte v8, v6, v0

    add-int/lit8 v0, v0, 0x1

    goto :goto_2

    :cond_4
    new-array v2, v1, [B

    :goto_3
    if-gtz v0, :cond_6

    :goto_4
    invoke-virtual {p3}, Ljava/io/ByteArrayOutputStream;->toByteArray()[B

    move-result-object p2

    iget-boolean v0, p1, LvUK9P3/igXxg0/pqvuU0/sm/saDho4;->isPadding:Z

    if-eqz v0, :cond_5

    iget p1, p1, LvUK9P3/igXxg0/pqvuU0/sm/saDho4;->mode:I

    if-nez p1, :cond_5

    invoke-direct {p0, p2, v5}, LvUK9P3/igXxg0/pqvuU0/sm/nZ1J30;->h8hDD0([BI)[B

    move-result-object p2

    :cond_5
    invoke-virtual {v3}, Ljava/io/ByteArrayInputStream;->close()V

    invoke-virtual {p3}, Ljava/io/ByteArrayOutputStream;->close()V

    return-object p2

    :cond_6
    new-array v4, v1, [B

    new-array v6, v1, [B

    new-array v7, v1, [B

    invoke-virtual {v3, v4}, Ljava/io/ByteArrayInputStream;->read([B)I

    invoke-static {v4, v5, v2, v5, v1}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    iget-object v8, p1, LvUK9P3/igXxg0/pqvuU0/sm/saDho4;->sk:[J

    invoke-direct {p0, v8, v4, v6}, LvUK9P3/igXxg0/pqvuU0/sm/nZ1J30;->hiQL01([J[B[B)V

    move v4, v5

    :goto_5
    if-lt v4, v1, :cond_7

    invoke-static {v2, v5, p2, v5, v1}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    invoke-virtual {p3, v7}, Ljava/io/ByteArrayOutputStream;->write([B)V

    add-int/lit8 v0, v0, -0x10

    goto :goto_3

    :cond_7
    aget-byte v8, v6, v4

    aget-byte v9, p2, v4

    xor-int/2addr v8, v9

    int-to-byte v8, v8

    aput-byte v8, v7, v4

    add-int/lit8 v4, v4, 0x1

    goto :goto_5

    :cond_8
    new-instance p1, Ljava/lang/Exception;

    const-string p2, "DnaV"

    invoke-static/range {p2 .. p2}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p2

    invoke-direct {p1, p2}, Ljava/lang/Exception;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_9
    new-instance p1, Ljava/lang/Exception;

    const-string p2, "Dnav"

    invoke-static/range {p2 .. p2}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p2

    invoke-direct {p1, p2}, Ljava/lang/Exception;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public sm4_crypt_ecb(LvUK9P3/igXxg0/pqvuU0/sm/saDho4;[B)[B
    .locals 5
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    if-eqz p2, :cond_4

    iget-boolean v0, p1, LvUK9P3/igXxg0/pqvuU0/sm/saDho4;->isPadding:Z

    if-eqz v0, :cond_1

    iget v0, p1, LvUK9P3/igXxg0/pqvuU0/sm/saDho4;->mode:I

    const/4 v1, 0x1

    if-ne v0, v1, :cond_1

    invoke-direct {p0, p2, v1}, LvUK9P3/igXxg0/pqvuU0/sm/nZ1J30;->h8hDD0([BI)[B

    move-result-object p2

    :cond_1
    array-length v0, p2

    new-instance v1, Ljava/io/ByteArrayInputStream;

    invoke-direct {v1, p2}, Ljava/io/ByteArrayInputStream;-><init>([B)V

    new-instance p2, Ljava/io/ByteArrayOutputStream;

    invoke-direct {p2}, Ljava/io/ByteArrayOutputStream;-><init>()V

    :goto_1
    if-gtz v0, :cond_3

    invoke-virtual {p2}, Ljava/io/ByteArrayOutputStream;->toByteArray()[B

    move-result-object v0

    iget-boolean v2, p1, LvUK9P3/igXxg0/pqvuU0/sm/saDho4;->isPadding:Z

    if-eqz v2, :cond_2

    iget p1, p1, LvUK9P3/igXxg0/pqvuU0/sm/saDho4;->mode:I

    if-nez p1, :cond_2

    const/4 p1, 0x0

    invoke-direct {p0, v0, p1}, LvUK9P3/igXxg0/pqvuU0/sm/nZ1J30;->h8hDD0([BI)[B

    move-result-object v0

    :cond_2
    invoke-virtual {v1}, Ljava/io/ByteArrayInputStream;->close()V

    invoke-virtual {p2}, Ljava/io/ByteArrayOutputStream;->close()V

    return-object v0

    :cond_3
    const/16 v2, 0x10

    new-array v3, v2, [B

    new-array v2, v2, [B

    invoke-virtual {v1, v3}, Ljava/io/ByteArrayInputStream;->read([B)I

    iget-object v4, p1, LvUK9P3/igXxg0/pqvuU0/sm/saDho4;->sk:[J

    invoke-direct {p0, v4, v3, v2}, LvUK9P3/igXxg0/pqvuU0/sm/nZ1J30;->hiQL01([J[B[B)V

    invoke-virtual {p2, v2}, Ljava/io/ByteArrayOutputStream;->write([B)V

    add-int/lit8 v0, v0, -0x10

    goto :goto_1

    :cond_4
    new-instance p1, Ljava/lang/Exception;

    const-string p2, "DnaM"

    invoke-static/range {p2 .. p2}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p2

    invoke-direct {p1, p2}, Ljava/lang/Exception;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public sm4_setkey_dec(LvUK9P3/igXxg0/pqvuU0/sm/saDho4;[B)V
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    if-eqz p1, :cond_3

    if-eqz p2, :cond_2

    array-length v0, p2

    const/16 v1, 0x10

    if-ne v0, v1, :cond_2

    const/4 v0, 0x0

    iput v0, p1, LvUK9P3/igXxg0/pqvuU0/sm/saDho4;->mode:I

    iget-object v2, p1, LvUK9P3/igXxg0/pqvuU0/sm/saDho4;->sk:[J

    invoke-direct {p0, v2, p2}, LvUK9P3/igXxg0/pqvuU0/sm/nZ1J30;->nX4WA9([J[B)V

    :goto_1
    if-lt v0, v1, :cond_1

    return-void

    :cond_1
    iget-object p2, p1, LvUK9P3/igXxg0/pqvuU0/sm/saDho4;->sk:[J

    invoke-direct {p0, p2, v0}, LvUK9P3/igXxg0/pqvuU0/sm/nZ1J30;->lBrcu4([JI)V

    add-int/lit8 v0, v0, 0x1

    goto :goto_1

    :cond_2
    new-instance p1, Ljava/lang/Exception;

    const-string p2, "Dnak"

    invoke-static/range {p2 .. p2}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p2

    invoke-direct {p1, p2}, Ljava/lang/Exception;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_3
    new-instance p1, Ljava/lang/Exception;

    const-string p2, "Dnag"

    invoke-static/range {p2 .. p2}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p2

    invoke-direct {p1, p2}, Ljava/lang/Exception;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public sm4_setkey_enc(LvUK9P3/igXxg0/pqvuU0/sm/saDho4;[B)V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    if-eqz p1, :cond_2

    if-eqz p2, :cond_1

    array-length v0, p2

    const/16 v1, 0x10

    if-ne v0, v1, :cond_1

    const/4 v0, 0x1

    iput v0, p1, LvUK9P3/igXxg0/pqvuU0/sm/saDho4;->mode:I

    iget-object p1, p1, LvUK9P3/igXxg0/pqvuU0/sm/saDho4;->sk:[J

    invoke-direct {p0, p1, p2}, LvUK9P3/igXxg0/pqvuU0/sm/nZ1J30;->nX4WA9([J[B)V

    return-void

    :cond_1
    new-instance p1, Ljava/lang/Exception;

    const-string p2, "Dnad"

    invoke-static/range {p2 .. p2}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p2

    invoke-direct {p1, p2}, Ljava/lang/Exception;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_2
    new-instance p1, Ljava/lang/Exception;

    const-string p2, "Dnaa"

    invoke-static/range {p2 .. p2}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p2

    invoke-direct {p1, p2}, Ljava/lang/Exception;-><init>(Ljava/lang/String;)V

    throw p1
.end method
