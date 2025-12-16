@ExtendWith(MockitoExtension.class)
class SafetyServiceTest {

    @Mock
    private SafetyRepository repository;

    @InjectMocks
    private SafetyService service;

    @Test
    void testIsAllowed() {
        SafetyRecord record = new SafetyRecord();
        record.setBanned(false);

        when(repository.findByPassengerId(1L)).thenReturn(record);

        boolean allowed = service.isAllowed(1L);

        assertTrue(allowed);
    }
}
