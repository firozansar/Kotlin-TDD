package info.firozansari.payment

import io.mockk.every
import io.mockk.impl.annotations.MockK
import io.mockk.junit5.MockKExtension
import io.mockk.verify
import org.junit.jupiter.api.Assertions.assertTrue
import org.junit.jupiter.api.BeforeEach
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.assertThrows
import org.junit.jupiter.api.extension.ExtendWith

@ExtendWith(MockKExtension::class)
class PaymentBrokerTest {

    @MockK
    private lateinit var wallet: WalletInterface

    @MockK
    private lateinit var provider: PaymentProviderInterface

    private lateinit var broker: PaymentBroker

    @BeforeEach
    fun setUp() {
        broker = PaymentBroker(wallet, provider)
    }

    @Test
    fun `pay succeeds when wallet has funds and provider is available`() {
        // Arrange
        val amount = 10
        val walletId = 42

        every { wallet.balance } returns 20
        every { wallet.id } returns walletId
        every { provider.isAvailable } returns true
        every { provider.deposit(walletId, amount) } returns true

        // Act & Assert
        assertTrue(broker.pay(amount))
        verify(exactly = 1) { provider.deposit(walletId, amount) }
    }

    @Test
    fun `pay throws InsufficientFundsException when wallet balance is lower than amount`() {
        // Arrange
        val amount = 10
        every { wallet.balance } returns 9

        // Act & Assert
        assertThrows<InsufficientFundsException> {
            broker.pay(amount)
        }
        verify(exactly = 0) { provider.deposit(any(), any()) }
    }

    @Test
    fun `pay throws ProviderNotAvailableException when provider is unavailable`() {
        // Arrange
        val amount = 10
        every { wallet.balance } returns 20
        every { provider.isAvailable } returns false

        // Act & Assert
        assertThrows<ProviderNotAvailableException> {
            broker.pay(amount)
        }
        verify(exactly = 0) { provider.deposit(any(), any()) }
    }
}
